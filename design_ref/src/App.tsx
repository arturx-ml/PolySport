import { useState } from 'react';
import { Entry } from './components/Entry';
import { Dashboard } from './components/Dashboard';
import { Markets } from './components/Markets';
import { MarketDetails } from './components/MarketDetails';
import { MyBets } from './components/MyBets';
import { Settings } from './components/Settings';

export type Screen = 'entry' | 'dashboard' | 'markets' | 'market-details' | 'my-bets' | 'settings';

export interface Market {
  id: string;
  title: string;
  event: string;
  sport: string;
  yesProb: number;
  noProb: number;
  volume24h: string;
  sparkline: number[];
  resolveDate: string;
  liquidity: string;
  priceHistory: { date: string; yes: number; no: number }[];
  volumeHistory: { date: string; volume: number }[];
}

export interface Bet {
  id: string;
  marketTitle: string;
  outcome: 'YES' | 'NO';
  entryProb: number;
  currentProb: number;
  amount: string;
  pnl: number;
}

function App() {
  const [currentScreen, setCurrentScreen] = useState<Screen>('entry');
  const [selectedMarketId, setSelectedMarketId] = useState<string | null>(null);

  const navigateToMarket = (marketId: string) => {
    setSelectedMarketId(marketId);
    setCurrentScreen('market-details');
  };

  const navigateBack = () => {
    setCurrentScreen('dashboard');
  };

  const renderScreen = () => {
    switch (currentScreen) {
      case 'entry':
        return <Entry onEnter={() => setCurrentScreen('dashboard')} onMarketClick={navigateToMarket} />;
      case 'dashboard':
        return <Dashboard onNavigate={setCurrentScreen} onMarketClick={navigateToMarket} />;
      case 'markets':
        return <Markets onNavigate={setCurrentScreen} onMarketClick={navigateToMarket} />;
      case 'market-details':
        return <MarketDetails marketId={selectedMarketId} onBack={navigateBack} />;
      case 'my-bets':
        return <MyBets onNavigate={setCurrentScreen} />;
      case 'settings':
        return <Settings onNavigate={setCurrentScreen} />;
      default:
        return <Entry onEnter={() => setCurrentScreen('dashboard')} onMarketClick={navigateToMarket} />;
    }
  };

  return (
    <div className="min-h-screen bg-[#0F1115] text-white flex items-center justify-center p-4">
      <div className="w-full max-w-[430px] h-[932px] bg-[#0F1115] overflow-hidden rounded-[32px] shadow-2xl">
        {renderScreen()}
      </div>
    </div>
  );
}

export default App;
