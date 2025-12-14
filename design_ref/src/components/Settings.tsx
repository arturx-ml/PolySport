import { Moon, Bell, Database, DollarSign, Info, ChevronRight } from 'lucide-react';
import { BottomNav } from './BottomNav';
import type { Screen } from '../App';

interface SettingsProps {
  onNavigate: (screen: Screen) => void;
}

export function Settings({ onNavigate }: SettingsProps) {
  const settingsSections = [
    {
      title: 'Appearance',
      items: [
        {
          icon: Moon,
          label: 'Theme',
          value: 'Dark only',
          disabled: true
        }
      ]
    },
    {
      title: 'Preferences',
      items: [
        {
          icon: Bell,
          label: 'Notifications',
          value: 'Enabled'
        },
        {
          icon: DollarSign,
          label: 'Currency',
          value: 'USD'
        }
      ]
    },
    {
      title: 'Data',
      items: [
        {
          icon: Database,
          label: 'Data Providers',
          value: ''
        }
      ]
    },
    {
      title: 'About',
      items: [
        {
          icon: Info,
          label: 'About & Legal',
          value: ''
        }
      ]
    }
  ];

  return (
    <div className="h-full flex flex-col bg-[#0F1115]">
      {/* Header */}
      <div className="flex-none px-6 pt-16 pb-6">
        <h1 className="text-[28px] tracking-tight mb-1">Settings</h1>
        <p className="text-[13px] text-[#888C94]">Preferences and configuration</p>
      </div>

      {/* Content */}
      <div className="flex-1 overflow-auto px-6 pb-24">
        {settingsSections.map((section, sectionIdx) => (
          <div key={section.title} className={sectionIdx > 0 ? 'mt-8' : ''}>
            <h2 className="text-[13px] uppercase tracking-[1.2px] text-[#5A5E66] mb-4">
              {section.title}
            </h2>

            <div className="bg-[#1A1D23] rounded-[18px] border border-[#25282F] overflow-hidden">
              {section.items.map((item, itemIdx) => {
                const Icon = item.icon;
                
                return (
                  <div key={item.label}>
                    <button
                      disabled={item.disabled}
                      className={`w-full flex items-center justify-between p-5 transition-colors ${
                        item.disabled
                          ? 'cursor-not-allowed opacity-50'
                          : 'hover:bg-[#1F2229]'
                      }`}
                    >
                      <div className="flex items-center gap-4">
                        <div className="w-9 h-9 rounded-[12px] bg-[#0F1115] flex items-center justify-center">
                          <Icon className="w-4 h-4 text-[#6366F1]" strokeWidth={1.5} />
                        </div>
                        <span className="text-[14px] text-[#E8EAED]">{item.label}</span>
                      </div>

                      <div className="flex items-center gap-3">
                        {item.value && (
                          <span className="text-[13px] text-[#5A5E66]">{item.value}</span>
                        )}
                        {!item.disabled && (
                          <ChevronRight className="w-4 h-4 text-[#5A5E66]" strokeWidth={1.5} />
                        )}
                      </div>
                    </button>

                    {itemIdx < section.items.length - 1 && (
                      <div className="h-px bg-[#25282F] mx-5" />
                    )}
                  </div>
                );
              })}
            </div>
          </div>
        ))}

        {/* Data Providers Card */}
        <div className="mt-6 bg-[#1A1D23] rounded-[18px] p-5 border border-[#25282F]">
          <h3 className="text-[13px] text-[#E8EAED] mb-4">Data Providers</h3>
          
          <div className="space-y-3">
            <div className="flex items-center justify-between">
              <div className="flex items-center gap-3">
                <div className="w-8 h-8 rounded-full bg-[#6366F1]/20 flex items-center justify-center">
                  <div className="text-[14px]">◇</div>
                </div>
                <div>
                  <div className="text-[13px] text-[#E8EAED]">Polymarket</div>
                  <div className="text-[10px] text-[#5A5E66]">Prediction markets</div>
                </div>
              </div>
              <div className="w-2 h-2 rounded-full bg-[#10B981]" />
            </div>

            <div className="h-px bg-[#25282F]" />

            <div className="flex items-center justify-between">
              <div className="flex items-center gap-3">
                <div className="w-8 h-8 rounded-full bg-[#8247E5]/20 flex items-center justify-center">
                  <div className="text-[14px]">⬡</div>
                </div>
                <div>
                  <div className="text-[13px] text-[#E8EAED]">Polygon</div>
                  <div className="text-[10px] text-[#5A5E66]">Blockchain data</div>
                </div>
              </div>
              <div className="w-2 h-2 rounded-full bg-[#10B981]" />
            </div>
          </div>
        </div>

        {/* Version */}
        <div className="mt-8 text-center">
          <div className="text-[11px] text-[#5A5E66]">PolyStats v1.0.0</div>
          <div className="text-[10px] text-[#3F4349] mt-1">Premium Analytics Platform</div>
        </div>
      </div>

      {/* Bottom Navigation */}
      <BottomNav active="settings" onNavigate={onNavigate} />
    </div>
  );
}
