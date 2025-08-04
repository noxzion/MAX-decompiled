package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class s62 implements Parcelable, jt0 {
    public static final Parcelable.Creator<s62> CREATOR;
    public static final /* synthetic */ pz4 X;
    public static final qr4 b;
    public static final s62 c;
    public static final /* synthetic */ s62[] o;
    public final String a;

    static {
        s62 s62Var = new s62("LOCAL_ID", 0, "local");
        c = s62Var;
        s62[] s62VarArr = {s62Var, new s62("SERVER_ID", 1, "server")};
        o = s62VarArr;
        X = new pz4(s62VarArr);
        b = new qr4(8);
        CREATOR = new h6(23);
    }

    public s62(String str, int i, String str2) {
        this.a = str2;
    }

    public static s62 valueOf(String str) {
        return (s62) Enum.valueOf(s62.class, str);
    }

    public static s62[] values() {
        return (s62[]) o.clone();
    }

    @Override // defpackage.jt0
    public final Object a(String str) {
        b.getClass();
        return qr4.r(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }
}
