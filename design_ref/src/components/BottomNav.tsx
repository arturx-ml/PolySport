import { LayoutDashboard, LineChart, Target, Settings as SettingsIcon } from 'lucide-react';
import type { Screen } from '../App';

interface BottomNavProps {
  active: 'dashboard' | 'markets' | 'my-bets' | 'settings';
  onNavigate: (screen: Screen) => void;
}

export function BottomNav({ active, onNavigate }: BottomNavProps) {
  const navItems = [
    { id: 'dashboard' as const, icon: LayoutDashboard, label: 'Overview', screen: 'dashboard' as Screen },
    { id: 'markets' as const, icon: LineChart, label: 'Markets', screen: 'markets' as Screen },
    { id: 'my-bets' as const, icon: Target, label: 'My Bets', screen: 'my-bets' as Screen },
    { id: 'settings' as const, icon: SettingsIcon, label: 'Settings', screen: 'settings' as Screen }
  ];

  return (
    <div className="absolute bottom-0 left-0 right-0 bg-[#1A1D23]/95 backdrop-blur-xl border-t border-[#25282F]">
      <div className="grid grid-cols-4 h-[80px]">
        {navItems.map((item) => {
          const Icon = item.icon;
          const isActive = active === item.id;

          return (
            <button
              key={item.id}
              onClick={() => onNavigate(item.screen)}
              className="flex flex-col items-center justify-center gap-1 transition-colors"
            >
              <Icon
                className={`w-5 h-5 ${
                  isActive ? 'text-[#6366F1]' : 'text-[#5A5E66]'
                }`}
                strokeWidth={1.5}
              />
              <span
                className={`text-[10px] ${
                  isActive ? 'text-[#6366F1]' : 'text-[#5A5E66]'
                }`}
              >
                {item.label}
              </span>
            </button>
          );
        })}
      </div>
    </div>
  );
}
