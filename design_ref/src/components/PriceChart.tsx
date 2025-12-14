import { LineChart, Line, ResponsiveContainer, YAxis } from 'recharts';

interface PriceChartProps {
  data: { date: string; yes: number; no: number }[];
}

export function PriceChart({ data }: PriceChartProps) {
  return (
    <div className="h-[200px] -mx-2">
      <ResponsiveContainer width="100%" height="100%">
        <LineChart data={data} margin={{ top: 5, right: 5, bottom: 5, left: 5 }}>
          <YAxis
            domain={[0, 100]}
            hide={true}
          />
          <Line
            type="monotone"
            dataKey="yes"
            stroke="#10B981"
            strokeWidth={2}
            dot={false}
            animationDuration={500}
          />
          <Line
            type="monotone"
            dataKey="no"
            stroke="#EF4444"
            strokeWidth={2}
            dot={false}
            animationDuration={500}
          />
        </LineChart>
      </ResponsiveContainer>
    </div>
  );
}
