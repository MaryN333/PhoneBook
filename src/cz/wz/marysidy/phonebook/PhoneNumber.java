package cz.wz.marysidy.phonebook;

import java.util.Objects;

public class PhoneNumber {
    private Code code;
    private String phoneNumber;

    public PhoneNumber(Code code, String phoneNumber) {
        this.code = code;
        this.phoneNumber = phoneNumber;
    }

    public Code getCode() {
        return code;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PhoneNumber that = (PhoneNumber) o;
        return Objects.equals(getCode(), that.getCode()) && Objects.equals(getPhoneNumber(), that.getPhoneNumber());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCode(), getPhoneNumber());
    }

    @Override
    public String toString() {
        return "PhoneNumber{" + code + phoneNumber;
    }
}
