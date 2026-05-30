'use client'

import React, { useState } from 'react'
import {
  Search, Zap, TrendingUp, Layers,
  Play, GitBranch, MessageSquare,
  ShieldAlert, Eye, Trophy
} from 'lucide-react'

export const tensorTraceTimelineData = [
  {
    id: 1,
    title: 'Deconstruct',
    date: 'Stage 01',
    content: 'Break the problem down — restate it plainly, identify edge cases, and expose the naive first instinct before writing a single line of code.',
    category: 'Analysis',
    icon: Search,
    relatedIds: [2],
    status: 'completed' as const,
    energy: 85,
  },
  {
    id: 2,
    title: 'Brute Force',
    date: 'Stage 02',
    content: 'Write the simple, readable solution first. Every line commented. Understand the bottleneck before optimising.',
    category: 'Code',
    icon: Zap,
    relatedIds: [1, 3],
    status: 'completed' as const,
    energy: 70,
  },
  {
    id: 3,
    title: 'Optimise',
    date: 'Stage 03',
    content: 'The aha moment — find the core insight that unlocks efficiency. Time and space complexity justified line by line.',
    category: 'Code',
    icon: TrendingUp,
    relatedIds: [2, 4],
    status: 'completed' as const,
    energy: 95,
  },
  {
    id: 4,
    title: 'Pattern',
    date: 'Stage 04',
    content: 'Name the pattern. Understand why it fits. Learn the 3 signals that tell you to use it next time.',
    category: 'Learning',
    icon: Layers,
    relatedIds: [3, 5],
    status: 'in-progress' as const,
    energy: 90,
  },
  {
    id: 5,
    title: 'Visual Trace',
    date: 'Stage 05',
    content: 'Watch the algorithm run frame by frame. Every variable, every pointer, every decision — animated.',
    category: 'Animation',
    icon: Play,
    relatedIds: [4, 6],
    status: 'in-progress' as const,
    energy: 88,
  },
  {
    id: 6,
    title: 'Similar Problems',
    date: 'Stage 06',
    content: '6 problems ordered by difficulty — a study path that cements the pattern through progression.',
    category: 'Practice',
    icon: GitBranch,
    relatedIds: [5, 7],
    status: 'pending' as const,
    energy: 75,
  },
  {
    id: 7,
    title: 'Interview Prep',
    date: 'Stage 07',
    content: 'Word-for-word interview script, follow-up questions, and red flags to avoid — for this exact problem.',
    category: 'Career',
    icon: MessageSquare,
    relatedIds: [6, 1],
    status: 'pending' as const,
    energy: 80,
  },
]

type TimelineNode = typeof tensorTraceTimelineData[number]

interface RadialOrbitalTimelineProps {
  timelineData?: TimelineNode[]
}

export default function RadialOrbitalTimeline({
  timelineData = tensorTraceTimelineData
}: RadialOrbitalTimelineProps) {
  const [selectedNodeId, setSelectedNodeId] = useState<number>(4) // default to Stage 4 - Pattern
  
  const selectedNode = timelineData.find(node => node.id === selectedNodeId) || timelineData[0]
  const totalNodes = timelineData.length
  const radius = 180 // Radius of orbit path in pixels

  return (
    <div className="relative w-full bg-[#0A0A0F] py-12 px-6 flex flex-col xl:flex-row items-center justify-center gap-12 overflow-hidden border-t border-b border-[#1f2937]">
      {/* Absolute ambient glow backgrounds */}
      <div className="absolute top-1/2 left-1/4 -translate-y-1/2 w-96 h-96 bg-[#00CC6A]/5 rounded-full blur-[100px] pointer-events-none" />
      <div className="absolute bottom-1/4 right-1/4 w-80 h-80 bg-[#00994F]/5 rounded-full blur-[90px] pointer-events-none" />

      {/* Visual Interactive Orbit Map Area */}
      <div className="relative w-[380px] h-[380px] md:w-[450px] md:h-[450px] flex items-center justify-center shrink-0 z-20">
        
        {/* SVG connection lines and circle paths */}
        <svg className="absolute inset-0 w-full h-full pointer-events-none" viewBox="0 0 450 450">
          {/* Main concentric orbit track */}
          <circle 
            cx="225" 
            cy="225" 
            r={radius} 
            fill="none" 
            stroke="#1f2937" 
            strokeWidth="2" 
            strokeDasharray="4 8"
          />
          
          {/* Dynamic highlighted links to connected neighbor stages */}
          {timelineData.map((node, i) => {
            const angleFrom = (i / totalNodes) * 2 * Math.PI - Math.PI / 2
            const xFrom = 225 + Math.cos(angleFrom) * radius
            const yFrom = 225 + Math.sin(angleFrom) * radius

            return node.relatedIds.map(relId => {
              const relIndex = timelineData.findIndex(n => n.id === relId)
              if (relIndex === -1) return null

              const angleTo = (relIndex / totalNodes) * 2 * Math.PI - Math.PI / 2
              const xTo = 225 + Math.cos(angleTo) * radius
              const yTo = 225 + Math.sin(angleTo) * radius

              const isHighlighted = selectedNodeId === node.id || selectedNodeId === relId

              return (
                <line
                  key={`link-${node.id}-${relId}`}
                  x1={xFrom}
                  y1={yFrom}
                  x2={xTo}
                  y2={yTo}
                  stroke={isHighlighted ? '#00CC6A' : '#1f2937'}
                  strokeWidth={isHighlighted ? '2' : '1'}
                  opacity={isHighlighted ? '0.6' : '0.2'}
                  className="transition-all duration-300"
                />
              )
            })
          })}
        </svg>

        {/* Central Orb Energy Hub */}
        <div className="absolute w-[100px] h-[100px] rounded-full bg-gradient-to-br from-[#00CC6A] via-[#00994F] to-[#0A0A0F] shadow-[0_0_40px_rgba(0,204,106,0.3)] flex flex-col items-center justify-center text-center p-2 border border-[#00CC6A]/20 transition-transform duration-500 hover:scale-105">
          <div className="text-[10px] font-mono text-white/50 tracking-widest uppercase">TT Core</div>
          <div className="text-xs font-bold text-white tracking-tight">PIPELINE</div>
          {/* Pulsing orbit rings inside central orb */}
          <div className="absolute inset-0 rounded-full border border-[#00CC6A]/40 animate-ping opacity-25" style={{ animationDuration: '3s' }} />
        </div>

        {/* Orbit Node Points */}
        {timelineData.map((node, index) => {
          const angle = (index / totalNodes) * 2 * Math.PI - Math.PI / 2
          const x = Math.cos(angle) * radius
          const y = Math.sin(angle) * radius
          
          const IconComponent = node.icon
          const isSelected = selectedNodeId === node.id
          
          return (
            <button
              key={node.id}
              onClick={() => setSelectedNodeId(node.id)}
              className={`absolute w-12 h-12 md:w-14 md:h-14 rounded-full flex items-center justify-center border transition-all duration-300 focus:outline-none focus:ring-2 focus:ring-[#00CC6A]/50 z-20 ${
                isSelected
                  ? 'bg-white border-[#00CC6A] text-black shadow-[0_0_25px_rgba(0,204,106,0.4)] scale-110'
                  : 'bg-[#111118] border-[#1f2937] text-gray-400 hover:text-white hover:border-[#00CC6A]/50 hover:scale-105'
              }`}
              style={{
                transform: `translate(${x}px, ${y}px)`,
                left: 'calc(50% - 24px)', // adjustments for sizing center offset
                top: 'calc(50% - 24px)',
              }}
              title={`${node.date}: ${node.title}`}
            >
              <IconComponent className="w-5 h-5 md:w-6 md:h-6" />
              
              {/* Highlight Ring around completed nodes */}
              {node.status === 'completed' && !isSelected && (
                <span className="absolute -top-1 -right-1 w-3.5 h-3.5 rounded-full bg-[#00994F] border border-[#0A0A0F] flex items-center justify-center">
                  <span className="w-1.5 h-1.5 rounded-full bg-white" />
                </span>
              )}
              {node.status === 'in-progress' && !isSelected && (
                <span className="absolute -top-1 -right-1 w-3.5 h-3.5 rounded-full bg-amber-500 border border-[#0A0A0F] flex items-center justify-center">
                  <span className="w-1.5 h-1.5 rounded-full bg-white animate-pulse" />
                </span>
              )}
              
              {/* Small dynamic index number outside ring */}
              <span className={`absolute -bottom-6 text-[10px] font-mono tracking-wider font-semibold uppercase ${
                isSelected ? 'text-[#00CC6A]' : 'text-gray-500'
              }`}>
                {node.date}
              </span>
            </button>
          )
        })}
      </div>

      {/* Information Selected Node Card Details Side panel */}
      <div className="w-full max-w-[500px] z-20 flex flex-col">
        <div className="bg-[#111118]/90 border border-[#1f2937] rounded-2xl p-6 shadow-2xl backdrop-blur-md transition-all duration-300 min-h-[340px] flex flex-col justify-between">
          <div>
            {/* Top Row: Meta info and Stage Index */}
            <div className="flex items-center justify-between gap-4 mb-4">
              <span className="text-[11px] font-mono border border-[#00994F] text-[#00CC6A] rounded-full px-2.5 py-0.5 font-bold uppercase tracking-wider">
                {selectedNode.category}
              </span>
              
              {/* Status Badge */}
              <span className={`text-[10px] uppercase font-bold tracking-widest px-2.5 py-0.5 rounded-md flex items-center gap-1 ${
                selectedNode.status === 'completed'
                  ? 'bg-[#00994F]/10 text-[#00CC6A] border border-[#00994F]/25'
                  : selectedNode.status === 'in-progress'
                  ? 'bg-amber-500/10 text-amber-400 border border-amber-500/25 animate-pulse'
                  : 'bg-gray-800 text-gray-400 border border-gray-700'
              }`}>
                {selectedNode.status.replace('-', ' ')}
              </span>
            </div>

            {/* Stage Title */}
            <h3 className="text-3xl font-bold text-white tracking-tight font-display mb-1.5 flex items-center gap-3">
              <span className="text-xl font-mono text-[#00CC6A]">{selectedNode.date}.</span>
              {selectedNode.title}
            </h3>

            {/* Description Text */}
            <p className="text-[#9CA3AF] text-sm md:text-base leading-relaxed mb-6">
              {selectedNode.content}
            </p>
          </div>

          <div>
            {/* Energy Complexity Metric Slider */}
            <div className="mb-5">
              <div className="flex items-center justify-between text-xs font-mono text-gray-400 mb-1.5">
                <span className="flex items-center gap-1.5">
                  <ShieldAlert className="w-3.5 h-3.5 text-[#00CC6A]" /> Focus & Intellect Depth
                </span>
                <span className="text-[#00CC6A] font-bold">{selectedNode.energy}%</span>
              </div>
              <div className="h-2 w-full bg-gray-800 rounded-full overflow-hidden">
                <div 
                  className="h-full rounded-full bg-gradient-to-r from-[#00994F] to-[#00CC6A] transition-all duration-500 ease-out"
                  style={{ width: `${selectedNode.energy}%` }}
                />
              </div>
            </div>

            {/* Action Buttons */}
            <div className="flex items-center gap-3">
              <button 
                onClick={() => alert(`Launching visualizer for ${selectedNode.title}...`)}
                className="flex-1 bg-white hover:bg-gray-100 text-black py-2.5 px-4 rounded-xl font-bold text-xs flex items-center justify-center gap-2 transition-all"
              >
                <Eye className="w-4 h-4" /> Start Stage Analysis
              </button>
              <button 
                onClick={() => alert(`Reviewing previous tests and summaries for ${selectedNode.title}`)}
                className="bg-[#111118] border border-[#1f2937] hover:border-[#00CC6A]/50 text-white p-2.5 rounded-xl transition-all"
                title="Mark Completed"
              >
                <Trophy className="w-4 h-4 text-[#00CC6A]" />
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  )
}
