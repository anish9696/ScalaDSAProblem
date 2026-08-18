object TrappingRainWaterProblem extends App {
  private def maxArea(height: Array[Int]): Int = {
    if (height.length < 2) {
      return 0
    }

    var left = 0
    var right = height.length - 1
    var bestArea = 0

    while (left < right) {
      val width = right - left
      val currentArea = Math.min(height(left), height(right)) * width
      bestArea = Math.max(bestArea, currentArea)

      if (height(left) < height(right)) {
        left += 1
      } else {
        right -= 1
      }
    }

    bestArea
  }

  private def trap(height: Array[Int]): Int = {
    if (height.isEmpty) {
      return 0
    }

    val leftArray = Array.ofDim[Int](height.length)
    val rightArray = Array.ofDim[Int](height.length)

    leftArray(0) = height(0)
    for (i <- 1 until height.length) {
      leftArray(i) = Math.max(height(i), leftArray(i - 1))
    }

    rightArray(height.length - 1) = height(height.length - 1)
    for (i <- height.length - 2 to 0 by -1) {
      rightArray(i) = Math.max(height(i), rightArray(i + 1))
    }

    var water = 0
    for (i <- height.indices) {
      water += Math.min(leftArray(i), rightArray(i)) - height(i)
    }

    water
  }

  private val sampleHeight = Array(1, 8, 6, 2, 5, 4, 8, 3, 7)
  println(s"Container max area: ${maxArea(sampleHeight)}")
  println(s"Trapped rain water: ${trap(sampleHeight)}")
}
