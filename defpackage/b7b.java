package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class b7b implements Parcelable {
    public static final Parcelable.Creator<b7b> CREATOR;
    public static final /* synthetic */ b7b[] X;
    public static final /* synthetic */ pz4 Y;
    public static final gf6 b;
    public static final b7b c;
    public static final b7b o;
    public final String a;

    static {
        b7b b7bVar = new b7b("SETUP_NEW_ADMIN", 0, "setup_new_admin");
        c = b7bVar;
        b7b b7bVar2 = new b7b("CHANGE_ADMIN", 1, "change_admin");
        o = b7bVar2;
        b7b[] b7bVarArr = {b7bVar, b7bVar2};
        X = b7bVarArr;
        Y = new pz4(b7bVarArr);
        b = new gf6(15);
        CREATOR = new x3b(5);
    }

    public b7b(String str, int i, String str2) {
        this.a = str2;
    }

    public static b7b valueOf(String str) {
        return (b7b) Enum.valueOf(b7b.class, str);
    }

    public static b7b[] values() {
        return (b7b[]) X.clone();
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
