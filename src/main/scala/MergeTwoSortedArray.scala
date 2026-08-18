object Solution extends App {
  def findMedianSortedArrays(nums1: Array[Int], nums2: Array[Int]): Array[Int] = {
    (nums1 ++ nums2).sorted.reverse
  }
  println(findMedianSortedArrays(Array(1, 3), Array(2)).mkString("Array(", ", ", ")"))
}
