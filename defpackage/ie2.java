package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ie2 implements Parcelable {
    public static final Parcelable.Creator<ie2> CREATOR;
    public static final ie2 a;
    public static final ie2 b;
    public static final /* synthetic */ ie2[] c;
    public static final /* synthetic */ pz4 o;

    static {
        ie2 ie2Var = new ie2("MEDIA", 0);
        a = ie2Var;
        ie2 ie2Var2 = new ie2("FILE", 1);
        ie2 ie2Var3 = new ie2("LINK", 2);
        ie2 ie2Var4 = new ie2("AUDIO", 3);
        b = ie2Var4;
        ie2[] ie2VarArr = {ie2Var, ie2Var2, ie2Var3, ie2Var4};
        c = ie2VarArr;
        o = new pz4(ie2VarArr);
        CREATOR = new h6(24);
    }

    public static ie2 valueOf(String str) {
        return (ie2) Enum.valueOf(ie2.class, str);
    }

    public static ie2[] values() {
        return (ie2[]) c.clone();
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
