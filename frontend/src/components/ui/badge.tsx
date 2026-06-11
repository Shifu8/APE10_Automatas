import type { HTMLAttributes } from "react";
import { cn } from "../../utils/cn";

interface BadgeProps extends HTMLAttributes<HTMLSpanElement> {
  tone?: "neutral" | "success" | "warning" | "danger";
}

const tones: Record<NonNullable<BadgeProps["tone"]>, string> = {
  neutral: "border-white/14 bg-white/7 text-slate-200",
  success: "border-cyan-300/35 bg-cyan-300/12 text-cyan-100",
  warning: "border-amber-300/35 bg-amber-300/12 text-amber-100",
  danger: "border-red-300/35 bg-red-400/13 text-red-100",
};

export function Badge({ className, tone = "neutral", ...props }: BadgeProps) {
  return (
    <span
      className={cn(
        "inline-flex items-center rounded-sm border px-2 py-1 text-xs font-semibold backdrop-blur",
        tones[tone],
        className,
      )}
      {...props}
    />
  );
}
