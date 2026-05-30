import React from 'react'
import AppNav from '@/components/shared/appNav'

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="en">
      <body className="bg-[#0A0A0F] min-h-screen">
        <main className="pb-28">   {/* padding so content doesn't hide behind nav */}
          {children}
        </main>

        {/* Persistent bottom nav — hidden on landing page */}
        <AppNav />
      </body>
    </html>
  )
}
