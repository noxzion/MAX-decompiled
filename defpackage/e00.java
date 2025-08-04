package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;

/* loaded from: classes2.dex */
public enum e00 {
    UNKNOWN("UNKNOWN"),
    CONTROL("CONTROL"),
    PHOTO("PHOTO"),
    VIDEO("VIDEO"),
    AUDIO("AUDIO"),
    STICKER("STICKER"),
    SHARE("SHARE"),
    APP("APP"),
    CALL("CALL"),
    FILE("FILE"),
    CONTACT("CONTACT"),
    PRESENT("PRESENT"),
    INLINE_KEYBOARD("INLINE_KEYBOARD"),
    LOCATION("LOCATION"),
    REPLY_KEYBOARD("REPLY_KEYBOARD"),
    VIDEO_MSG("VIDEO_MSG");

    public static final HashSet G0;
    public static final HashSet H0;
    public static final HashSet I0;
    public static final HashSet J0;
    public static final HashSet K0;
    public static final HashSet L0;
    public static final HashSet M0;
    public final String a;

    static {
        e00 e00Var = PHOTO;
        e00 e00Var2 = VIDEO;
        e00 e00Var3 = AUDIO;
        e00 e00Var4 = SHARE;
        e00 e00Var5 = FILE;
        e00 e00Var6 = LOCATION;
        G0 = new HashSet(Arrays.asList(e00Var, e00Var2, e00Var3, e00Var4, e00Var5));
        H0 = new HashSet(Arrays.asList(e00Var, e00Var2));
        I0 = new HashSet(Collections.singletonList(e00Var4));
        ArrayList arrayList = new ArrayList(1);
        Object obj = new Object[]{e00Var5}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        J0 = new HashSet(Collections.unmodifiableList(arrayList));
        K0 = new HashSet(Collections.singletonList(e00Var3));
        L0 = new HashSet(Collections.singletonList(e00Var5));
        M0 = new HashSet(Collections.singletonList(e00Var6));
    }

    e00(String str) {
        this.a = str;
    }

    public static e00 a(String str) {
        str.getClass();
        switch (str) {
            case "LOCATION":
                return LOCATION;
            case "STICKER":
                return STICKER;
            case "VIDEO_MSG":
                return VIDEO_MSG;
            case "INLINE_KEYBOARD":
                return INLINE_KEYBOARD;
            case "APP":
                return APP;
            case "CALL":
                return CALL;
            case "FILE":
                return FILE;
            case "AUDIO":
                return AUDIO;
            case "PHOTO":
                return PHOTO;
            case "SHARE":
                return SHARE;
            case "VIDEO":
                return VIDEO;
            case "PRESENT":
                return PRESENT;
            case "CONTACT":
                return CONTACT;
            case "CONTROL":
                return CONTROL;
            case "REPLY_KEYBOARD":
                return REPLY_KEYBOARD;
            default:
                return UNKNOWN;
        }
    }
}
