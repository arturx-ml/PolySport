import { TrendingUp, ChevronRight } from 'lucide-react';
import { mockMarkets } from '../data/mockData';
import { MiniSparkline } from './MiniSparkline';

interface EntryProps {
  onEnter: () => void;
  onMarketClick: (marketId: string) => void;
}

export function Entry({ onEnter, onMarketClick }: EntryProps) {
  const topMarkets = mockMarkets.slice(0, 3);

  return (
    <div className="h-full flex flex-col bg-[#0F1115] p-6">
      {/* Header */}
      <div className="flex-none pt-16 pb-12">
        <div className="flex items-center gap-3 mb-3">
          <div className="w-12 h-12 rounded-[16px] bg-gradient-to-br from-[#4F46E5]/20 to-[#6366F1]/10 border border-[#4F46E5]/30 flex items-center justify-center">
            <TrendingUp className="w-6 h-6 text-[#6366F1]" strokeWidth={1.5} />
          </div>
          <h1 className="text-[32px] tracking-tight">
            Poly<span className="text-[#6366F1]">Stats</span>
          </h1>
        </div>
        <p className="text-[#888C94] text-[15px] tracking-wide ml-[60px]">
          Smart Sports Prediction Insights
        </p>
      </div>

      {/* Active Markets */}
      <div className="flex-1 overflow-auto">
        <div className="mb-4">
          <h2 className="text-[13px] uppercase tracking-[1.2px] text-[#5A5E66] mb-4">
            Active Markets
          </h2>
        </div>

        <div className="space-y-3">
          {topMarkets.map((market) => (
            <button
              key={market.id}
              onClick={() => onMarketClick(market.id)}
              className="w-full bg-[#1A1D23] rounded-[20px] p-5 border border-[#25282F] hover:border-[#4F46E5]/30 transition-all"
            >
              <div className="flex items-start justify-between mb-4">
                <div className="flex-1 text-left">
                  <div className="text-[11px] text-[#6366F1] uppercase tracking-[1px] mb-1">
                    {market.sport}
                  </div>
                  <h3 className="text-[15px] text-[#E8EAED] leading-snug mb-2">
                    {market.title}
                  </h3>
                </div>
                <ChevronRight className="w-5 h-5 text-[#5A5E66] flex-none mt-1" strokeWidth={1.5} />
              </div>

              {/* Probability Bar */}
              <div className="mb-3">
                <div className="flex items-center justify-between text-[12px] mb-2">
                  <span className="text-[#10B981]">YES {market.yesProb}%</span>
                  <span className="text-[#EF4444]">NO {market.noProb}%</span>
                </div>
                <div className="h-[6px] bg-[#0F1115] rounded-full overflow-hidden flex">
                  <div
                    className="bg-gradient-to-r from-[#10B981] to-[#10B981]/80"
                    style={{ width: `${market.yesProb}%` }}
                  />
                  <div
                    className="bg-gradient-to-r from-[#EF4444]/80 to-[#EF4444]"
                    style={{ width: `${market.noProb}%` }}
                  />
                </div>
              </div>

              {/* Bottom Row */}
              <div className="flex items-center justify-between">
                <div className="text-[12px] text-[#5A5E66]">
                  24h Vol: <span className="text-[#888C94]">{market.volume24h}</span>
                </div>
                <div className="w-20 h-8">
                  <MiniSparkline data={market.sparkline} />
                </div>
              </div>
            </button>
          ))}
        </div>
      </div>

      {/* CTA */}
      <div className="flex-none pt-6 pb-8">
        <button
          onClick={onEnter}
          className="w-full bg-[#6366F1] hover:bg-[#5558E3] text-white rounded-[18px] h-[56px] transition-all shadow-lg shadow-[#6366F1]/20"
        >
          Open Dashboard
        </button>
      </div>
    </div>
  );
}
