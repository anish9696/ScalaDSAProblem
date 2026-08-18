object LongestCommonPrefix extends App{
  def longestCommonPrefix(strs: Array[String]): String = {
    if (strs == null || strs.isEmpty) return ""
    val sortedArray = strs.sorted
    val firstString = sortedArray(0)
    val lastString = sortedArray(sortedArray.length -1)
    var index = 0
    while (index < firstString.length &&
      index < lastString.length &&
      firstString(index) == lastString(index)) {
      index += 1
    }
    firstString.substring(0, index)
  }
}
