public class ConvertANumberToHexadecimal{
    public String toHex(int num) {

        if (num == 0) {
            return "0";
        }

        String hexValues = "0123456789abcdef";
        String result = "";

        long number = num;

        if (number < 0) {
            number = number + 4294967296L;
        }

        while (number != 0) {

            long remainder = number % 16;

            result = hexValues.charAt((int) remainder) + result;

            number = number / 16;
        }

        return result;
    }
}