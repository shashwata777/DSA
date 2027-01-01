
public class prac284 {

    class VersionControl {
        int badVersion = 4;

        boolean isBadVersion(int version) {
            return version >= badVersion;
        }
    }

    public int firstBadVersion(int n) {

        VersionControl vc = new VersionControl();

        int left = 1;
        int right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (vc.isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    public static void main(String[] args) {

        prac284 obj = new prac284();

        System.out.println(obj.firstBadVersion(5));
    }
}
