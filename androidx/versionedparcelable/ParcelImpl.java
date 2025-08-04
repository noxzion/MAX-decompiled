package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch9;
import defpackage.h1f;
import defpackage.i1f;
import java.lang.reflect.InvocationTargetException;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new ch9(19);
    public final i1f a;

    public ParcelImpl(i1f i1fVar) {
        this.a = i1fVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        new h1f(parcel).l(this.a);
    }

    public ParcelImpl(Parcel parcel) {
        this.a = new h1f(parcel).h();
    }
}
