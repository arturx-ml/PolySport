import { useState } from 'react';
import { Search } from 'lucide-react';
import { mockMarkets } from '../data/mockData';
import { BottomNav } from './BottomNav';
import type { Screen } from '../App';

interface MarketsProps {
  onNavigate: (screen: Screen) => void;
  onMarketClick: (marketId: string) => void;
}

export function Markets({ onNavigate, onMarketClick }: MarketsProps) {
  const [activeFilter, setActiveFilter] = useState<string>('All');
  const filters = ['All', 'Football', 'UFC', 'Basketball', 'Baseball'];

  const filteredMarkets = activeFilter === 'All'
    ? mockMarkets
    : mockMarkets.filter(m => m.sport === activeFilter);

  return (
    <div className="h-full flex flex-col bg-[#0F1115]">
      {/* Header */}
      <div className="flex-none px-6 pt-16 pb-6">
        <h1 className="text-[28px] tracking-tight mb-1">Markets</h1>
        <p className="text-[13px] text-[#888C94]">Explore sports prediction markets</p>
      </div>

      {/* Search */}
      <div className="flex-none px-6 mb-4">
        <div className="relative">
          <Search className="absolute left-4 top-1/2 -translate-y-1/2 w-4 h-4 text-[#5A5E66]" strokeWidth={1.5} />
          <input
            type="text"
            placeholder="Search markets..."
            className="w-full bg-[#1A1D23] border border-[#25282F] rounded-[16px] pl-11 pr-4 h-[48px] text-[14px] text-[#E8EAED] placeholder:text-[#5A5E66] focus:outline-none focus:border-[#4F46E5]/30"
          />
        </div>
      </div>

      {/* Filters */}
      <div className="flex-none px-6 mb-4">
        <div className="flex gap-2 overflow-x-auto pb-2">
          {filters.map((filter) => (
            <button
              key={filter}
              onClick={() => setActiveFilter(filter)}
              className={`flex-none px-4 h-[36px] rounded-[12px] text-[13px] transition-all ${
                activeFilter === filter
                  ? 'bg-[#6366F1] text-white'
                  : 'bg-[#1A1D23] text-[#888C94] border border-[#25282F] hover:border-[#4F46E5]/30'
              }`}
            >
              {filter}
            </button>
          ))}
        </div>
      </div>

      {/* Markets List */}
      <div className="flex-1 overflow-auto px-6 pb-24">
        <div className="space-y-3">
          {filteredMarkets.map((market) => (
            <button
              key={market.id}
              onClick={() => onMarketClick(market.id)}
              className="w-full bg-[#1A1D23] rounded-[18px] p-5 border border-[#25282F] hover:border-[#4F46E5]/30 transition-all"
            >
              <div className="flex items-start justify-between mb-3">
                <div className="flex-1 text-left">
                  <div className="text-[10px] text-[#6366F1] uppercase tracking-[1px] mb-1">
                    {market.sport}
                  </div>
                  <h3 className="text-[14px] text-[#E8EAED] leading-snug mb-1">
                    {market.title}
                  </h3>
                  <div className="text-[11px] text-[#5A5E66]">
                    Resolves {market.resolveDate}
                  </div>
                </div>
              </div>

              {/* Probabilities */}
              <div className="grid grid-cols-2 gap-3 mb-3">
                <div className="bg-[#0F1115] rounded-[12px] p-3">
                  <div className="text-[10px] text-[#10B981] mb-1">YES</div>
                  <div className="text-[20px] text-[#E8EAED]">{market.yesProb}%</div>
                </div>
                <div className="bg-[#0F1115] rounded-[12px] p-3">
                  <div className="text-[10px] text-[#EF4444] mb-1">NO</div>
                  <div className="text-[20px] text-[#E8EAED]">{market.noProb}%</div>
                </div>
              </div>

              {/* Volume */}
              <div className="flex items-center justify-between">
                <div className="text-[11px] text-[#5A5E66]">
                  Volume: <span className="text-[#888C94]">{market.volume24h}</span>
                </div>
                <div className="text-[11px] text-[#5A5E66]">
                  Liquidity: <span className="text-[#888C94]">{market.liquidity}</span>
                </div>
              </div>
            </button>
          ))}
        </div>
      </div>

      {/* Bottom Navigation */}
      <BottomNav active="markets" onNavigate={onNavigate} />
    </div>
  );
}
