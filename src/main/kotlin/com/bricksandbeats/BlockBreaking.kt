package com.bricksandbeats

import net.minecraft.core.BlockPos
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.state.BlockState
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

/**
 * Скорость ломания блоков зомби (портировано из версии 26.2).
 * Мягкие блоки падают почти сразу, твёрдые — непропорционально дольше:
 * время ~ твёрдость^1.4 (камень ~3x медленнее земли на единицу твёрдости, обсидиан — минуты).
 */
object BlockBreaking {
	/** Доля блока, ломаемая за тик (1.0 = готово). speed: 1.0 = голые руки, алмазная кирка = 8. */
	fun perTick(level: Level, pos: BlockPos, state: BlockState, speed: Float): Float {
		val h = state.getDestroySpeed(level, pos)
		if (h < 0f) return 0f
		var ticks = (max(h, 0.05f).toDouble().pow(1.4) * 30.0 / max(0.25f, speed)).toFloat()
		ticks = max(3f, min(2400f, ticks))
		return 1f / ticks
	}
}
