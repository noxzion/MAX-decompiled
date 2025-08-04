package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c8b implements Parcelable {
    public static final Parcelable.Creator<c8b> CREATOR;
    public static final /* synthetic */ pz4 X;
    public static final ns7 b;
    public static final c8b c;
    public static final /* synthetic */ c8b[] o;
    public final String a;

    static {
        c8b c8bVar = new c8b("CREATE", 0, "create");
        c = c8bVar;
        c8b[] c8bVarArr = {c8bVar, new c8b("EDIT", 1, "edit")};
        o = c8bVarArr;
        X = new pz4(c8bVarArr);
        b = new ns7(15);
        CREATOR = new x3b(6);
    }

    public c8b(String str, int i, String str2) {
        this.a = str2;
    }

    public static c8b valueOf(String str) {
        return (c8b) Enum.valueOf(c8b.class, str);
    }

    public static c8b[] values() {
        return (c8b[]) o.clone();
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
