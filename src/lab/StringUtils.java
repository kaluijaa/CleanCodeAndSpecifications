package lab;

/** ส่วน A ข้อ 1 — Intention-Revealing Name + Pure Function */
public class StringUtils {
    /**
     * นับจำนวนสระ a,e,i,o,u (ไม่สนพิมพ์เล็ก/ใหญ่) ในข้อความ
     * @param text ข้อความ, ต้องไม่เป็น null
     * @return จำนวนสระที่พบ
     * @throws IllegalArgumentException ถ้า text เป็น null
     */
    public static int countVowels(String text) {
        // TODO: ถ้า text เป็น null ให้ throw IllegalArgumentException
        // TODO: วนนับสระ a,e,i,o,u (พิมพ์เล็ก/ใหญ่) แล้ว return
        //       (ใช้ตัวแปร local เท่านั้น = pure function)
        if (text == null) {
            throw new IllegalArgumentException("text can not be null");
        }
        int count = 0;
        String vowels = "aeiouAEIOU";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i); //เลือกดึงตัวอักษรตำแหน่ง i
            if (vowels.indexOf(c) != -1) { //เช็คว่า c มีอยู่ใน vowels มั้ย
                count++;
            }
        }
        return count;
    }
}
