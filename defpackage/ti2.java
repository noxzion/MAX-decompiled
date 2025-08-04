package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ti2 implements Parcelable {
    public static final Parcelable.Creator<ti2> CREATOR;
    public static final ti2 X;
    public static final /* synthetic */ ti2[] Y;
    public static final ti2 a;
    public static final ti2 b;
    public static final ti2 c;
    public static final ti2 o;

    static {
        ti2 ti2Var = new ti2("DIALOG_MESSAGE", 0);
        a = ti2Var;
        ti2 ti2Var2 = new ti2("CHAT_MESSAGE", 1);
        b = ti2Var2;
        ti2 ti2Var3 = new ti2("CHANNEL_MESSAGE", 2);
        c = ti2Var3;
        ti2 ti2Var4 = new ti2("GROUP_CHAT", 3);
        o = ti2Var4;
        ti2 ti2Var5 = new ti2("SCHEDULED_MESSAGE", 4);
        X = ti2Var5;
        Y = new ti2[]{ti2Var, ti2Var2, ti2Var3, ti2Var4, ti2Var5};
        CREATOR = new h6(26);
    }

    public static ti2 valueOf(String str) {
        return (ti2) Enum.valueOf(ti2.class, str);
    }

    public static ti2[] values() {
        return (ti2[]) Y.clone();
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
