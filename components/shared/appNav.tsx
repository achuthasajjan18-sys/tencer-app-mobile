'use client'

import React from 'react'
import { LimelightNav } from '@/components/ui/limelightNav'
import type { NavItem } from '@/components/ui/limelightNav'
import {
  LayoutDashboard,
  Layers,
  BookOpen,
  CalendarDays,
  History,
} from 'lucide-react'
import { useRouter, usePathname } from 'next/navigation'

const useAppNavItems = (): NavItem[] => {
  const router = useRouter()
  return [
    {
      id: 'dashboard',
      icon: <LayoutDashboard />,
      label: 'Dashboard',
      onClick: () => router.push('/dashboard'),
    },
    {
      id: 'patternExplorer',
      icon: <Layers />,
      label: 'Patterns',
      onClick: () => router.push('/patternExplorer'),
    },
    {
      id: 'flashCards',
      icon: <BookOpen />,
      label: 'Flashcards',
      onClick: () => router.push('/flashCards'),
    },
    {
      id: 'studyPlan',
      icon: <CalendarDays />,
      label: 'Study Plan',
      onClick: () => router.push('/studyPlan'),
    },
    {
      id: 'history',
      icon: <History />,
      label: 'History',
      onClick: () => router.push('/history'),
    },
  ]
}

export default function AppNav() {
  const pathname = usePathname()
  if (pathname === '/') return null   // hide on landing page

  const navItems = useAppNavItems()
  const activeIndex = getActiveIndex(pathname)

  return (
    <div className="fixed bottom-6 left-1/2 -translate-x-1/2 z-50">
      <LimelightNav
        items={navItems}
        defaultActiveIndex={activeIndex}
        className="
          bg-[#111118]
          border-[#1f2937]
          rounded-2xl
          shadow-[0_8px_32px_rgba(0,0,0,0.6)]
          backdrop-blur-md
          px-4
        "
        limelightClassName="bg-[#00CC6A] shadow-[0_50px_15px_#00CC6A]"
        iconClassName="text-[#F9FAFB]"
      />
    </div>
  )
}

// Map current route to active tab index
function getActiveIndex(pathname: string): number {
  const routeMap: Record<string, number> = {
    '/dashboard':       0,
    '/patternExplorer': 1,
    '/flashCards':      2,
    '/studyPlan':       3,
    '/history':         4,
  }
  return routeMap[pathname] ?? 0
}
