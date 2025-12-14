import { TrendingUp, TrendingDown } from 'lucide-react';
import { mockBets } from '../data/mockData';
import { BottomNav } from './BottomNav';
import type { Screen } from '../App';

interface MyBetsProps {
  onNavigate: (screen: Screen) => void;
}

export function MyBets({ onNavigate }: MyBetsProps) {
  const totalPnL = mockBets.reduce((sum, bet) => sum + bet.pnl, 0);
  const winningBets = mockBets.filter(bet => bet.pnl > 0).length;

  return (
    <div className="h-full flex flex-col bg-[#0F1115]">
      {/* Header */}
      <div className="flex-none px-6 pt-16 pb-6">
        <h1 className="text-[28px] tracking-tight mb-1">My Bets</h1>
        <p className="text-[13px] text-[#888C94]">Active positions</p>
      </div>

      {/* Summary */}
      <div className="flex-none px-6 mb-6">
        <div className="bg-[#1A1D23] rounded-[20px] p-6 border border-[#25282F]">
          <div className="grid grid-cols-2 gap-6">
            <div>
              <div className="text-[11px] text-[#5A5E66] uppercase tracking-[1px] mb-1">
                Total P&L
              </div>
              <div className={`text-[28px] flex items-center gap-2 ${
                totalPnL >= 0 ? 'text-[#10B981]' : 'text-[#EF4444]'
              }`}>
                ${Math.abs(totalPnL).toFixed(2)}
                {totalPnL >= 0 ? (
                  <TrendingUp className="w-5 h-5" strokeWidth={2} />
                ) : (
                  <TrendingDown className="w-5 h-5" strokeWidth={2} />
                )}
              </div>
            </div>
            <div>
              <div className="text-[11px] text-[#5A5E66] uppercase tracking-[1px] mb-1">
                Win Rate
              </div>
              <div className="text-[28px] text-[#E8EAED]">
                {Math.round((winningBets / mockBets.length) * 100)}%
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* Positions List */}
      <div className="flex-1 overflow-auto px-6 pb-24">
        <div className="mb-4">
          <h2 className="text-[13px] uppercase tracking-[1.2px] text-[#5A5E66]">
            Active Positions ({mockBets.length})
          </h2>
        </div>

        <div className="space-y-3">
          {mockBets.map((bet) => {
            const pnlPercent = ((bet.currentProb - bet.entryProb) / bet.entryProb) * 100;
            
            return (
              <div
                key={bet.id}
                className="bg-[#1A1D23] rounded-[18px] p-5 border border-[#25282F]"
              >
                {/* Header */}
                <div className="flex items-start justify-between mb-4">
                  <div className="flex-1">
                    <div className="text-[10px] uppercase tracking-[1px] mb-1" style={{
                      color: bet.outcome === 'YES' ? '#10B981' : '#EF4444'
                    }}>
                      {bet.outcome}
                    </div>
                    <h3 className="text-[14px] text-[#E8EAED] leading-snug">
                      {bet.marketTitle}
                    </h3>
                  </div>
                  <div className={`text-[16px] ${
                    bet.pnl >= 0 ? 'text-[#10B981]' : 'text-[#EF4444]'
                  }`}>
                    {bet.pnl >= 0 ? '+' : ''}{bet.pnl.toFixed(2)}
                  </div>
                </div>

                {/* Stats */}
                <div className="grid grid-cols-2 gap-4 mb-3">
                  <div className="bg-[#0F1115] rounded-[12px] p-3">
                    <div className="text-[10px] text-[#5A5E66] mb-1">Entry</div>
                    <div className="text-[18px] text-[#E8EAED]">{bet.entryProb}%</div>
                  </div>
                  <div className="bg-[#0F1115] rounded-[12px] p-3">
                    <div className="text-[10px] text-[#5A5E66] mb-1">Current</div>
                    <div className="text-[18px] text-[#E8EAED]">{bet.currentProb}%</div>
                  </div>
                </div>

                {/* Progress Bar */}
                <div className="mb-3">
                  <div className="h-[6px] bg-[#0F1115] rounded-full overflow-hidden">
                    <div
                      className={`h-full transition-all ${
                        bet.pnl >= 0
                          ? 'bg-gradient-to-r from-[#10B981] to-[#10B981]/80'
                          : 'bg-gradient-to-r from-[#EF4444] to-[#EF4444]/80'
                      }`}
                      style={{ width: `${Math.min(100, Math.abs(pnlPercent))}%` }}
                    />
                  </div>
                </div>

                {/* Footer */}
                <div className="flex items-center justify-between">
                  <div className="text-[11px] text-[#5A5E66]">
                    Amount: <span className="text-[#888C94]">{bet.amount}</span>
                  </div>
                  <div className={`text-[11px] ${
                    bet.pnl >= 0 ? 'text-[#10B981]' : 'text-[#EF4444]'
                  }`}>
                    {pnlPercent >= 0 ? '+' : ''}{pnlPercent.toFixed(1)}%
                  </div>
                </div>
              </div>
            );
          })}
        </div>
      </div>

      {/* Bottom Navigation */}
      <BottomNav active="my-bets" onNavigate={onNavigate} />
    </div>
  );
}
