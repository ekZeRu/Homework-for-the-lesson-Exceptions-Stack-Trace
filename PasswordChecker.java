public class PasswordChecker {
    private Integer minLength;
    private Integer maxRepeats;

    public void setMinLength(int minLength) {
        if (minLength < 0) {
            throw new IllegalArgumentException("Минимальная длина пароля не может быть отрицательной: " + minLength);
        }
        this.minLength = minLength;
    }

    public void setMaxRepeats(int maxRepeats) {
        if (maxRepeats <= 0) {
            throw new IllegalArgumentException("Максимальное количество повторений должно быть положительным: " + maxRepeats);
        }
        this.maxRepeats = maxRepeats;
    }

    public boolean verify(String password) {
        if (minLength == null || maxRepeats == null) {
            throw new IllegalStateException("Настройки чекера не заданы: необходимо вызвать setMinLength и setMaxRepeats");
        }
        if (password == null || password.length() < minLength) {
            return false;
        }
        return !hasTooManyRepeats(password, maxRepeats);
    }

    private boolean hasTooManyRepeats(String password, int maxRepeats) {
        int repeats = 1;
        for (int i = 1; i < password.length(); i++) {
            if (password.charAt(i) == password.charAt(i - 1)) {
                repeats++;
                if (repeats > maxRepeats) {
                    return true;
                }
            } else {
                repeats = 1;
            }
        }
        return false;
    }
}