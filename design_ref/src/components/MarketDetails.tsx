import { useState } from 'react';
import { ArrowLeft, TrendingUp, BarChart3, Droplets } from 'lucide-react';
import { mockMarkets } from '../data/mockData';
import { PriceChart } from './PriceChart';
import { VolumeChart } from './VolumeChart';

interface MarketDetailsProps {
  marketId: string | null;
  onBack: () => void;
}

type Tab = 'overview' | 'price' | 'liquidity';
type TimeRange = '7d' | '30d';

export function MarketDetails({ marketId, onBack }: MarketDetailsProps) {
  const [activeTab, setActiveTab] = useState<Tab>('overview');
  const [timeRange, setTimeRange] = useState<TimeRange>('7d');

  const market = mockMarkets.find(m => m.id === marketId) || mockMarkets[0];

  return (
    <div className="h-full flex flex-col bg-[#0F1115]">
      {/* Header */}
      <div className="flex-none px-6 pt-16 pb-6">
        <button
          onClick={onBack}
          className="flex items-center gap-2 text-[#888C94] mb-6 hover:text-[#E8EAED] transition-colors"
        >
          <ArrowLeft className="w-5 h-5" strokeWidth={1.5} />
          <span className="text-[14px]">Back</span>
        </button>

        <div className="text-[10px] text-[#6366F1] uppercase tracking-[1px] mb-2">
          {market.sport}
        </div>
        <h1 className="text-[24px] leading-tight text-[#E8EAED] mb-4">
          {market.title}
        </h1>
      </div>

      {/* Content */}
      <div className="flex-1 overflow-auto px-6 pb-6">
        {/* Probability Visualization */}
        <div className="bg-[#1A1D23] rounded-[20px] p-6 border border-[#25282F] mb-6">
          <div className="grid grid-cols-2 gap-4 mb-6">
            <div>
              <div className="text-[11px] text-[#10B981] uppercase tracking-[1px] mb-2">
                YES
              </div>
              <div className="text-[36px] text-[#E8EAED]">{market.yesProb}%</div>
              <div className="text-[12px] text-[#5A5E66] mt-1">
                Implied probability
              </div>
            </div>
            <div>
              <div className="text-[11px] text-[#EF4444] uppercase tracking-[1px] mb-2">
                NO
              </div>
              <div className="text-[36px] text-[#E8EAED]">{market.noProb}%</div>
              <div className="text-[12px] text-[#5A5E66] mt-1">
                Implied probability
              </div>
            </div>
          </div>

          <div className="h-[8px] bg-[#0F1115] rounded-full overflow-hidden flex">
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

        {/* Market Stats */}
        <div className="grid grid-cols-3 gap-3 mb-6">
          <div className="bg-[#1A1D23] rounded-[16px] p-4 border border-[#25282F]">
            <BarChart3 className="w-4 h-4 text-[#6366F1] mb-2" strokeWidth={1.5} />
            <div className="text-[11px] text-[#5A5E66] mb-1">Volume</div>
            <div className="text-[14px] text-[#E8EAED]">{market.volume24h}</div>
          </div>
          <div className="bg-[#1A1D23] rounded-[16px] p-4 border border-[#25282F]">
            <Droplets className="w-4 h-4 text-[#6366F1] mb-2" strokeWidth={1.5} />
            <div className="text-[11px] text-[#5A5E66] mb-1">Liquidity</div>
            <div className="text-[14px] text-[#E8EAED]">{market.liquidity}</div>
          </div>
          <div className="bg-[#1A1D23] rounded-[16px] p-4 border border-[#25282F]">
            <TrendingUp className="w-4 h-4 text-[#10B981] mb-2" strokeWidth={1.5} />
            <div className="text-[11px] text-[#5A5E66] mb-1">24h Change</div>
            <div className="text-[14px] text-[#10B981]">+{Math.floor(Math.random() * 10 + 2)}%</div>
          </div>
        </div>

        {/* Tabs */}
        <div className="flex gap-2 mb-6">
          {[
            { id: 'overview', label: 'Overview' },
            { id: 'price', label: 'Price' },
            { id: 'liquidity', label: 'Liquidity' }
          ].map((tab) => (
            <button
              key={tab.id}
              onClick={() => setActiveTab(tab.id as Tab)}
              className={`flex-1 h-[40px] rounded-[12px] text-[13px] transition-all ${
                activeTab === tab.id
                  ? 'bg-[#6366F1] text-white'
                  : 'bg-[#1A1D23] text-[#888C94] border border-[#25282F]'
              }`}
            >
              {tab.label}
            </button>
          ))}
        </div>

        {/* Chart Area */}
        {activeTab === 'price' && (
          <div className="bg-[#1A1D23] rounded-[20px] p-5 border border-[#25282F]">
            <div className="flex items-center justify-between mb-4">
              <h3 className="text-[13px] text-[#E8EAED]">Price History</h3>
              <div className="flex gap-2">
                {(['7d', '30d'] as TimeRange[]).map((range) => (
                  <button
                    key={range}
                    onClick={() => setTimeRange(range)}
                    className={`px-3 h-[28px] rounded-[8px] text-[11px] transition-all ${
                      timeRange === range
                        ? 'bg-[#6366F1] text-white'
                        : 'bg-[#0F1115] text-[#888C94]'
                    }`}
                  >
                    {range}
                  </button>
                ))}
              </div>
            </div>
            <PriceChart data={market.priceHistory} />
          </div>
        )}

        {activeTab === 'overview' && (
          <div className="space-y-3">
            <div className="bg-[#1A1D23] rounded-[20px] p-5 border border-[#25282F]">
              <h3 className="text-[13px] text-[#E8EAED] mb-3">Market Information</h3>
              <div className="space-y-3">
                <div className="flex justify-between">
                  <span className="text-[12px] text-[#5A5E66]">Resolves</span>
                  <span className="text-[12px] text-[#E8EAED]">{market.resolveDate}</span>
                </div>
                <div className="h-px bg-[#25282F]" />
                <div className="flex justify-between">
                  <span className="text-[12px] text-[#5A5E66]">Event</span>
                  <span className="text-[12px] text-[#E8EAED]">{market.event}</span>
                </div>
                <div className="h-px bg-[#25282F]" />
                <div className="flex justify-between">
                  <span className="text-[12px] text-[#5A5E66]">Data Source</span>
                  <span className="text-[12px] text-[#E8EAED]">Polymarket</span>
                </div>
              </div>
            </div>

            <div className="bg-[#1A1D23] rounded-[20px] p-5 border border-[#25282F]">
              <h3 className="text-[13px] text-[#E8EAED] mb-4">Volume Trend</h3>
              <VolumeChart data={market.volumeHistory} />
            </div>
          </div>
        )}

        {activeTab === 'liquidity' && (
          <div className="bg-[#1A1D23] rounded-[20px] p-5 border border-[#25282F]">
            <h3 className="text-[13px] text-[#E8EAED] mb-4">Liquidity Analysis</h3>
            <div className="space-y-4">
              <div>
                <div className="flex justify-between mb-2">
                  <span className="text-[12px] text-[#5A5E66]">Total Liquidity</span>
                  <span className="text-[12px] text-[#E8EAED]">{market.liquidity}</span>
                </div>
                <div className="h-2 bg-[#0F1115] rounded-full overflow-hidden">
                  <div className="h-full bg-gradient-to-r from-[#6366F1] to-[#4F46E5]" style={{ width: '78%' }} />
                </div>
              </div>
              <div className="h-px bg-[#25282F]" />
              <div className="text-[12px] text-[#888C94] leading-relaxed">
                Market depth indicates strong liquidity with minimal slippage expected for standard order sizes.
              </div>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}
