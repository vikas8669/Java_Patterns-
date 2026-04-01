
//  *  *  *  *  * 
//  *  *  *  *  * 
//  *  *  *  *  * 
//  *  *  *  *  *

// public class index {

//     public static void main() {
//         for(int i= 1; i<=4; i++) {
//             for(int j=1; j<=5; j++) {
//                 System.out.print(" * ");
//             }

//             System.out.println();
//         }
//     }
// }

// =======================================================================================================================

//  *  *  *  *  * 
//  *           * 
//  *           * 
//  *  *  *  *  * 

// public class pattrens {
//     public static void main(String[] args) {
//         int raw = 4;
//         int column = 5;
//         for(int i =1; i<=raw; i++ ) {
//             for(int j=1; j<=column; j++) {
//                 if(i==1 || i == raw || j == 1 || j == column ) {
//                     System.out.print(" * ");
//                 } else {
//                     System.out.print("   ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }

// ==========================================Half Pyramid==========================================================================
//  * 
//  *  * 
//  *  *  * 
//  *  *  *  *
// public class pattrens {

//     public static void main(String[] args) {
//         for(int i = 1; i<=4; i++) {
//             for(int j= 1; j<=i; j++) {
//                 System.out.print(" * ");
//             }
//             System.out.println();
//         }
//     }
// }

// ========================================== Inverted Half Pyramid=================================================================
//  *  *  *  * 
//  *  *  * 
//  *  * 
//  * 

// public class pattrens {

//     public static void main(String[] args) {
//         for(int i = 4; i>=1; i--) {
//             for(int j= 1; j<=i; j++) {
//                 System.out.print(" * ");
//             }
//             System.out.println();
//         }
//     }
// }

// ========================================== Inverted 180deg.. Half Pyramid=====================================================

//           * 
//        *  * 
//     *  *  * 
//  *  *  *  * 

// public class pattrens {

//     public static void main(String[] args) {
//         for(int i=1; i<=4; i++) {
//             for(int j=1; j<= 4-i; j++) {
//                 System.out.print("   ");
//             }
//             for(int k= 1; k<=i; k++) {
//                 System.out.print(" * ");
//             }
//             System.out.println();
//         }
//     }
// }

// ========================================== Half Pyramid Numbers =========================================
// 1
// 1 2
// 1 2 3
// 1 2 3 4

// public class pattrens {

//     public static void main(String[] args) {
//         int n = 4;
//         for(int i=1; i<=n; i++) {
//             for(int j =1; j<=i; j++) {
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//     }
// }

// ==========================================Inverted Half Pyramid Numbers =========================================

// 1 2 3 4 
// 1 2 3 
// 1 2 
// 1 

// public class pattrens {

//     public static void main(String[] args) {
//         int n =5;

//         for(int i=n; i>=1; i--) {
//             for(int j=1; j<=i; j++) {
//                 System.out.print(j+" ");
//             }
//             System.out.println();
//         }
//     }
// }

// ==========================================Floyd's Triangle =========================================

// 1 
// 2 3 
// 4 5 6 
// 7 8 9 10 
// 11 12 13 14 15

// public class pattrens {

//     public static void main(String[] args) {
//         int n = 5;
//         int number =1;
//         for(int i=1; i<=n; i++) {
//             for(int j =1; j<=i; j++) {
//                 System.out.print(number + " ");
//                 number++;
//             }

//             System.out.println();
//         }
//     }
// }

// ========================================== 0-1 Triangle =========================================

//  1 
//  0  1 
//  1  0  1 
//  0  1  0  1 
//  1  0  1  0  1

// public class pattrens {

//     public static void main(String[] args) {
//         int n = 5;
//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= i; j++) {
//                 if((i+j) % 2 == 0) {
//                     System.out.print(" 1 ");
//                 } else {
//                     System.out.print(" 0 ");
//                 }
//             }

//             System.out.println();
//         }
//     }
// }

// ========================================== Butterfly Pattren =========================================
// *                          * 
//  *  *                    *  * 
//  *  *  *              *  *  * 
//  *  *  *  *        *  *  *  * 
//  *  *  *  *  *  *  *  *  *  * 
//  *  *  *  *  *  *  *  *  *  * 
//  *  *  *  *        *  *  *  * 
//  *  *  *              *  *  * 
//  *  *                    *  * 
//  *                          * 

// public class pattrens {

//     public static void main(String[] args) {
//         int n =5;

//         for(int i=1; i<=n; i++) {
//             for(int j=1; j<=i; j++) {
//                 System.out.print(" * ");
//             }
//             for(int j =1; j<=2*(n-i); j++) {
//                 System.out.print("   ");
//             }

//             for(int j=1; j<=i; j++){
//                 System.out.print(" * ");
//             }
//             System.out.println();
//         }
//         for(int i=n; i>=1; i--) {
//             for(int j=1; j<=i; j++) {
//                 System.out.print(" * ");
//             }
//             for(int j =1; j<=2*(n-i); j++) {
//                 System.out.print("   ");
//             }

//             for(int j=1; j<=i; j++){
//                 System.out.print(" * ");
//             }
//             System.out.println();
//         }
//     }
// }

// ========================================== Solid Rhombus Pattren =========================================
//              *  *  *  *  * 
//           *  *  *  *  * 
//        *  *  *  *  * 
//     *  *  *  *  * 
//  *  *  *  *  * 

// public class pattrens {

//     public static void main(String[] args) {
//         int n =5 ;

//         for(int i= 1; i<=n; i++) {
//             for(int j=1; j<=n-i; j++) {
//               System.out.print("   ");
//             }
//             for(int k=1; k<=5; k++) {
//                 System.out.print(" * ");
//             }
//             System.out.println();
//         }
//     }
// }

// ========================================== pyramid Pattren =========================================

//         1   
//       2   2   
//     3   3   3   
//   4   4   4   4   
// 5   5   5   5   5 

// public class pattrens {

//     public static void main(String[] args) {
//         int n = 5;

//         for(int i =1; i<=n; i++) {
//             for(int j=1; j<=n-i; j++) {
//                 System.out.print("  ");
//             }
//             for(int k=1; k<=i; k++) {
//                 System.out.print(i + "   ");
//             }
//             System.out.println();
//         }
//     }
// }

// ==========================================  Pattren =========================================

//         *   
//       *   *   
//     *   *   *   
//   *   *   *   *   
// *   *   *   *   *   
//   *   *   *   *   
//     *   *   *   
//       *   *   
//         * 
// public class pattrens {

//     public static void main(String[] args) {

//  int n = 5;

//         for(int i =1; i<=n; i++) {
//             for(int j=1; j<=n-i; j++) {
//                 System.out.print("  ");
//             }
//             for(int k=1; k<=i; k++) {
//                 System.out.print("*"+ "   ");
//             }
//             System.out.println();
//         }
//         for(int i =4; i>=1; i--) {
//             for(int j=1; j<=n-i; j++) {
//                 System.out.print("  ");
//             }
//             for(int k=1; k<=i; k++) {
//                 System.out.print("*"+"   ");
//             }
//             System.out.println();
//         }
//     }
// }

// ==========================================  Pattren =========================================

// * * * * * 
//  * * * * 
//   * * * 
//    * * 
//     * 
//     * 
//    * * 
//   * * * 
//  * * * * 
// * * * * * 
// public class pattrens {

//     public static void main(String[] args) {
//         int n = 5;

//         for (int i = n; i >= 1; i--) {
//             for (int j = 1; j <= n - i; j++) {
//                 System.out.print(" ");

//             }
//             for (int k = 1; k <= i; k++) {
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= n - i; j++) {
//                 System.out.print(" ");

//             }
//             for (int k = 1; k <= i; k++) {
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }

//     }
// }




// ==========================================Palindrom  Pattren =========================================
//         1 
//       2 1 2  
//     3 2 1 2  3  
//   4 3 2 1 2  3  4  
// 5 4 3 2 1 2  3  4  5 

// public class pattrens {

//     public static void main(String[] args) {
//         int n =5;
//         for(int i=1; i<=n; i++) {
//             for(int j=1; j<=n-i; j++) {
//                 System.out.print("  ");
//             }
//             for(int j=i; j>=1; j--) {
//                 System.out.print(j +" ");
//             }
//             for(int j=2; j<=i; j++) {
//                 System.out.print(j +"  ");
//             }
//             System.out.println();
//         }
//     }
// }



// ==========================================Palindrom  Pattren =========================================


public class pattrens {

    public static void main(String[] args) {
        int n =5;
        for(int i= 1; i<=n; i++) {
            for(int j=1; j<=n-i; j++) {
                System.out.print(" ");
            }for(int k=1; k<=i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i= 4; i>=1; i--) {
            for(int j=1; j<=n-i; j++) {
                System.out.print(" ");
            }for(int k=1; k<=i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}