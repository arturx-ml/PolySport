import { TrendingUp, TrendingDown, ArrowUpRight } from 'lucide-react';
import { mockMarkets, mockStats } from '../data/mockData';
import { BottomNav } from './BottomNav';
import { MiniSparkline } from './MiniSparkline';
import type { Screen } from '../App';

interface DashboardProps {
  onNavigate: (screen: Screen) => void;
  onMarketClick: (marketId: string) => void;
}

export function Dashboard({ onNavigate, onMarketClick }: DashboardProps) {
  const topMovers = mockMarkets.slice(0, 4);

  return (
    <div className="h-full flex flex-col bg-[#0F1115]">
      {/* Header */}
      <div className="flex-none px-6 pt-16 pb-6">
        <h1 className="text-[28px] tracking-tight mb-1">Dashboard</h1>
        <p className="text-[13px] text-[#888C94]">Market intelligence overview</p>
      </div>

      {/* Content */}
      <div className="flex-1 overflow-auto px-6 pb-24">
        {/* Summary Card */}
        <div className="bg-[#1A1D23] rounded-[20px] p-6 border border-[#25282F] mb-6">
          <div className="grid grid-cols-3 gap-4">
            <div>
              <div className="text-[11px] text-[#5A5E66] uppercase tracking-[1px] mb-1">
                Markets
              </div>
              <div className="text-[24px] text-[#E8EAED]">{mockStats.trackedMarkets}</div>
            </div>
            <div>
              <div className="text-[11px] text-[#5A5E66] uppercase tracking-[1px] mb-1">
                Exposure
              </div>
              <div className="text-[24px] text-[#E8EAED]">{mockStats.exposure}</div>
            </div>
            <div>
              <div className="text-[11px] text-[#5A5E66] uppercase tracking-[1px] mb-1">
                PnL
              </div>
              <div className="text-[24px] text-[#10B981] flex items-center gap-1">
                {mockStats.pnl}
                <TrendingUp className="w-4 h-4" strokeWidth={2} />
              </div>
            </div>
          </div>
        </div>

        {/* Top Movers */}
        <div className="mb-6">
          <div className="flex items-center justify-between mb-4">
            <h2 className="text-[13px] uppercase tracking-[1.2px] text-[#5A5E66]">
              Top Movers
            </h2>
            <button
              onClick={() => onNavigate('markets')}
              className="text-[12px] text-[#6366F1] flex items-center gap-1"
            >
              See all
              <ArrowUpRight className="w-3 h-3" strokeWidth={2} />
            </button>
          </div>

          <div className="flex gap-3 overflow-x-auto pb-2 -mx-1 px-1">
            {topMovers.map((market) => (
              <button
                key={market.id}
                onClick={() => onMarketClick(market.id)}
                className="flex-none w-[280px] bg-[#1A1D23] rounded-[18px] p-4 border border-[#25282F] hover:border-[#4F46E5]/30 transition-all"
              >
                <div className="flex items-start justify-between mb-3">
                  <div className="flex-1 text-left">
                    <div className="text-[10px] text-[#6366F1] uppercase tracking-[1px] mb-1">
                      {market.sport}
                    </div>
                    <h3 className="text-[13px] text-[#E8EAED] leading-tight line-clamp-2">
                      {market.title}
                    </h3>
                  </div>
                  {market.yesProb > 60 ? (
                    <TrendingUp className="w-4 h-4 text-[#10B981] flex-none ml-2" strokeWidth={1.5} />
                  ) : (
                    <TrendingDown className="w-4 h-4 text-[#EF4444] flex-none ml-2" strokeWidth={1.5} />
                  )}
                </div>

                <div className="flex items-center justify-between">
                  <div className="text-[20px] text-[#E8EAED]">{market.yesProb}%</div>
                  <div className="w-16 h-6">
                    <MiniSparkline data={market.sparkline} />
                  </div>
                </div>

                <div className="text-[11px] text-[#5A5E66] mt-2">
                  Vol: {market.volume24h}
                </div>
              </button>
            ))}
          </div>
        </div>

        {/* Trending Sports */}
        <div className="mb-6">
          <h2 className="text-[13px] uppercase tracking-[1.2px] text-[#5A5E66] mb-4">
            Trending Sports
          </h2>

          <div className="grid grid-cols-3 gap-3">
            {['Football', 'UFC', 'Basketball'].map((sport, idx) => (
              <button
                key={sport}
                onClick={() => onNavigate('markets')}
                className="bg-[#1A1D23] rounded-[16px] p-4 border border-[#25282F] hover:border-[#4F46E5]/30 transition-all"
              >
                <div className="w-8 h-8 rounded-full bg-[#0F1115] flex items-center justify-center mb-3 mx-auto">
                  <div className="text-[18px]">
                    {idx === 0 ? '⚽' : idx === 1 ? '🥊' : '🏀'}
                  </div>
                </div>
                <div className="text-[12px] text-[#E8EAED]">{sport}</div>
              </button>
            ))}
          </div>
        </div>
      </div>

      {/* Bottom Navigation */}
      <BottomNav active="dashboard" onNavigate={onNavigate} />
    </div>
  );
}
