import type { Market, Bet } from '../App';

// Generate price history data
const generatePriceHistory = (baseYes: number) => {
  const history: { date: string; yes: number; no: number }[] = [];
  let currentYes = baseYes + (Math.random() - 0.5) * 20;
  
  for (let i = 30; i >= 0; i--) {
    const date = new Date();
    date.setDate(date.getDate() - i);
    
    // Add some random walk
    currentYes += (Math.random() - 0.5) * 5;
    currentYes = Math.max(20, Math.min(80, currentYes));
    
    const yes = Math.round(currentYes);
    const no = 100 - yes;
    
    history.push({
      date: date.toLocaleDateString('en-US', { month: 'short', day: 'numeric' }),
      yes,
      no
    });
  }
  
  return history;
};

// Generate volume history
const generateVolumeHistory = () => {
  const history: { date: string; volume: number }[] = [];
  
  for (let i = 14; i >= 0; i--) {
    const date = new Date();
    date.setDate(date.getDate() - i);
    
    history.push({
      date: date.toLocaleDateString('en-US', { month: 'short', day: 'numeric' }),
      volume: Math.floor(Math.random() * 500000 + 100000)
    });
  }
  
  return history;
};

// Generate sparkline data
const generateSparkline = () => {
  const data: number[] = [];
  let value = 50;
  
  for (let i = 0; i < 20; i++) {
    value += (Math.random() - 0.5) * 10;
    value = Math.max(20, Math.min(80, value));
    data.push(value);
  }
  
  return data;
};

export const mockMarkets: Market[] = [
  {
    id: '1',
    title: 'Will Arsenal finish in Premier League Top 4?',
    event: 'Premier League 2024/25',
    sport: 'Football',
    yesProb: 68,
    noProb: 32,
    volume24h: '$1.2M',
    sparkline: generateSparkline(),
    resolveDate: 'May 25, 2025',
    liquidity: '$2.8M',
    priceHistory: generatePriceHistory(68),
    volumeHistory: generateVolumeHistory()
  },
  {
    id: '2',
    title: 'Will Conor McGregor defeat Michael Chandler?',
    event: 'UFC 303',
    sport: 'UFC',
    yesProb: 72,
    noProb: 28,
    volume24h: '$890K',
    sparkline: generateSparkline(),
    resolveDate: 'Jun 29, 2025',
    liquidity: '$1.9M',
    priceHistory: generatePriceHistory(72),
    volumeHistory: generateVolumeHistory()
  },
  {
    id: '3',
    title: 'Will Lakers make NBA Playoffs 2025?',
    event: 'NBA Season 2024-25',
    sport: 'Basketball',
    yesProb: 54,
    noProb: 46,
    volume24h: '$760K',
    sparkline: generateSparkline(),
    resolveDate: 'Apr 13, 2025',
    liquidity: '$1.5M',
    priceHistory: generatePriceHistory(54),
    volumeHistory: generateVolumeHistory()
  },
  {
    id: '4',
    title: 'Will Manchester City win Champions League?',
    event: 'UCL 2024/25',
    sport: 'Football',
    yesProb: 61,
    noProb: 39,
    volume24h: '$1.5M',
    sparkline: generateSparkline(),
    resolveDate: 'May 31, 2025',
    liquidity: '$3.2M',
    priceHistory: generatePriceHistory(61),
    volumeHistory: generateVolumeHistory()
  },
  {
    id: '5',
    title: 'Will Islam Makhachev defend title vs Arman?',
    event: 'UFC 305',
    sport: 'UFC',
    yesProb: 79,
    noProb: 21,
    volume24h: '$620K',
    sparkline: generateSparkline(),
    resolveDate: 'Aug 17, 2025',
    liquidity: '$1.4M',
    priceHistory: generatePriceHistory(79),
    volumeHistory: generateVolumeHistory()
  },
  {
    id: '6',
    title: 'Will Celtics win over 50 games this season?',
    event: 'NBA Regular Season',
    sport: 'Basketball',
    yesProb: 83,
    noProb: 17,
    volume24h: '$940K',
    sparkline: generateSparkline(),
    resolveDate: 'Apr 13, 2025',
    liquidity: '$2.1M',
    priceHistory: generatePriceHistory(83),
    volumeHistory: generateVolumeHistory()
  },
  {
    id: '7',
    title: 'Will Dodgers win World Series 2025?',
    event: 'MLB Postseason',
    sport: 'Baseball',
    yesProb: 45,
    noProb: 55,
    volume24h: '$530K',
    sparkline: generateSparkline(),
    resolveDate: 'Nov 1, 2025',
    liquidity: '$1.1M',
    priceHistory: generatePriceHistory(45),
    volumeHistory: generateVolumeHistory()
  },
  {
    id: '8',
    title: 'Will Real Madrid sign Kylian Mbappe?',
    event: 'Summer Transfer Window',
    sport: 'Football',
    yesProb: 91,
    noProb: 9,
    volume24h: '$2.1M',
    sparkline: generateSparkline(),
    resolveDate: 'Sep 1, 2025',
    liquidity: '$4.5M',
    priceHistory: generatePriceHistory(91),
    volumeHistory: generateVolumeHistory()
  }
];

export const mockBets: Bet[] = [
  {
    id: 'b1',
    marketTitle: 'Will Arsenal finish in Premier League Top 4?',
    outcome: 'YES',
    entryProb: 62,
    currentProb: 68,
    amount: '$500',
    pnl: 48.39
  },
  {
    id: 'b2',
    marketTitle: 'Will Conor McGregor defeat Michael Chandler?',
    outcome: 'YES',
    entryProb: 75,
    currentProb: 72,
    amount: '$300',
    pnl: -12.00
  },
  {
    id: 'b3',
    marketTitle: 'Will Lakers make NBA Playoffs 2025?',
    outcome: 'NO',
    entryProb: 48,
    currentProb: 46,
    amount: '$400',
    pnl: 17.39
  },
  {
    id: 'b4',
    marketTitle: 'Will Manchester City win Champions League?',
    outcome: 'YES',
    entryProb: 58,
    currentProb: 61,
    amount: '$750',
    pnl: 38.79
  },
  {
    id: 'b5',
    marketTitle: 'Will Celtics win over 50 games this season?',
    outcome: 'YES',
    entryProb: 80,
    currentProb: 83,
    amount: '$600',
    pnl: 22.50
  }
];

export const mockStats = {
  trackedMarkets: 24,
  exposure: '$2.6K',
  pnl: '+$114.07'
};
