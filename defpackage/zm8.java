package defpackage;

import org.apache.http.client.methods.HttpDelete;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class zm8 {
    public static final zm8 A0;
    public static final zm8 B0;
    public static final zm8 C0;
    public static final /* synthetic */ zm8[] D0;
    public static final zm8 X;
    public static final zm8 Y;
    public static final zm8 Z;
    public static final zm8 a;
    public static final zm8 b;
    public static final zm8 c;
    public static final zm8 o;
    public static final zm8 w0;
    public static final zm8 x0;
    public static final zm8 y0;
    public static final zm8 z0;

    static {
        zm8 zm8Var = new zm8("FORWARD", 0);
        a = zm8Var;
        zm8 zm8Var2 = new zm8("COPY", 1);
        b = zm8Var2;
        zm8 zm8Var3 = new zm8("REPORT", 2);
        c = zm8Var3;
        zm8 zm8Var4 = new zm8("MARK_AS_UNREAD", 3);
        o = zm8Var4;
        zm8 zm8Var5 = new zm8("REPLY", 4);
        X = zm8Var5;
        zm8 zm8Var6 = new zm8(HttpDelete.METHOD_NAME, 5);
        Y = zm8Var6;
        zm8 zm8Var7 = new zm8("DELETE_FOR_ALL", 6);
        Z = zm8Var7;
        zm8 zm8Var8 = new zm8("PIN", 7);
        w0 = zm8Var8;
        zm8 zm8Var9 = new zm8("UNPIN", 8);
        x0 = zm8Var9;
        zm8 zm8Var10 = new zm8("SELECT", 9);
        y0 = zm8Var10;
        zm8 zm8Var11 = new zm8("EDIT", 10);
        z0 = zm8Var11;
        zm8 zm8Var12 = new zm8("SAVE_TO_GALLERY", 11);
        A0 = zm8Var12;
        zm8 zm8Var13 = new zm8("COPY_PHOTO", 12);
        B0 = zm8Var13;
        zm8 zm8Var14 = new zm8("SHARE_EXTERNAL", 13);
        C0 = zm8Var14;
        D0 = new zm8[]{zm8Var, zm8Var2, zm8Var3, zm8Var4, zm8Var5, zm8Var6, zm8Var7, zm8Var8, zm8Var9, zm8Var10, zm8Var11, zm8Var12, zm8Var13, zm8Var14};
    }

    public static zm8 valueOf(String str) {
        return (zm8) Enum.valueOf(zm8.class, str);
    }

    public static zm8[] values() {
        return (zm8[]) D0.clone();
    }
}
