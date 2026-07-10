package lab;

/**
 * ==========================================================================
 *  ส่วน B — ฝึกเขียน Spec (JavaDoc) เอง
 * --------------------------------------------------------------------------
 *  โค้ดข้างล่างนี้ "ทำงานถูกต้องแล้ว" — ห้ามแก้ตัวโค้ด
 *  หน้าที่ของนิสิต: อ่านโค้ด แล้วเติม JavaDoc ให้แต่ละเมธอด
 *
 *  ต้องมีอย่างน้อย:
 *    - บรรทัดสรุปว่าเมธอด "ทำอะไร" (what, ไม่ใช่ how)
 *    - @param   ของทุกพารามิเตอร์ พร้อมข้อจำกัด (pre-condition)
 *    - @return  อธิบายค่าที่คืน (post-condition)
 *    - @throws  ทุก exception ที่โยน พร้อมเงื่อนไข
 * ==========================================================================
 */
public class Specs {
    /**
     * คำค้นหาที่ต้องการในอาร์เรย์
     * @param arr อาร์เรย์ที่ใช้ค้นหา
     * @param key  คำที่ต้องการค้นหา
     * @return ตำแหน่งแรกของ key หากไม่พบคืนค่า -1
     * @throws IllegalArgumentException
     */

    // TODO ข้อ 4: เขียน JavaDoc ให้เมธอดนี้
    public static int firstIndexOf(int[] arr, int key) {

        if (arr == null) throw new IllegalArgumentException("arr must not be null");
        for (int i = 0; i < arr.length; i++)
            if (arr[i] == key) return i;
        return -1;
    }

    // TODO ข้อ 5: เขียน JavaDoc ให้เมธอดนี้
    /**
     * หาพื้นที่วงกลม 
     * @throws IllegalArgumentException รัศมีต้องมี่ค่ามากกว่า 0
     * @param radius รัศมี
     * @return พื้นที่วงกลม
     */
    public static double circleArea(double radius) {
        if (radius < 0) throw new IllegalArgumentException("radius must be >= 0");
        return Math.PI * radius * radius;
    }

    // TODO ข้อ 6: เขียน JavaDoc ให้เมธอดนี้
    /**
     * เอาช่องว่างหน้าหลีังออกและเปลี่ยนตัวอักษรตัวอักษรเป็นตัวพิมเล็ก
     * @param s ประโยค
     * @return ตัดช่องว่างหน้ากับหลัง และเปลี่ยนเป็นตัวพิมเล็ก
     */
    //   (เมธอดนี้ตัดช่องว่างหน้า-หลัง แล้วแปลงเป็นตัวพิมพ์เล็ก;
    //    input null ให้คืน string ว่าง)
    public static String normalize(String s) {
        if (s == null) return "";
        return s.trim().toLowerCase();
    }
}
