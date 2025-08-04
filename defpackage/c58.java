package defpackage;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;

/* loaded from: classes.dex */
public final class c58 implements Parcelable {
    public static final Parcelable.Creator<c58> CREATOR = new vf7(10);
    public final Bitmap X;
    public final Uri Y;
    public final Bundle Z;
    public final String a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence o;
    public final Uri w0;
    public MediaDescription x0;

    public c58(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.a = str;
        this.b = charSequence;
        this.c = charSequence2;
        this.o = charSequence3;
        this.X = bitmap;
        this.Y = uri;
        this.Z = bundle;
        this.w0 = uri2;
    }

    public static c58 a(Object obj) {
        Bundle bundle;
        Uri uriA = null;
        if (obj == null) {
            return null;
        }
        MediaDescription mediaDescription = (MediaDescription) obj;
        String strG = a58.g(mediaDescription);
        CharSequence charSequenceI = a58.i(mediaDescription);
        CharSequence charSequenceH = a58.h(mediaDescription);
        CharSequence charSequenceC = a58.c(mediaDescription);
        Bitmap bitmapE = a58.e(mediaDescription);
        Uri uriF = a58.f(mediaDescription);
        Bundle bundleD = a58.d(mediaDescription);
        if (bundleD == null) {
            bundleD = null;
        } else {
            vc8.a(bundleD);
            try {
                bundleD.isEmpty();
            } catch (BadParcelableException unused) {
            }
        }
        if (bundleD != null) {
            bundleD = new Bundle(bundleD);
        }
        if (bundleD != null) {
            Uri uri = (Uri) bundleD.getParcelable(MediaDescriptionCompat.DESCRIPTION_KEY_MEDIA_URI);
            if (uri == null) {
                bundle = bundleD;
                uriA = uri;
            } else if (bundleD.containsKey(MediaDescriptionCompat.DESCRIPTION_KEY_NULL_BUNDLE_FLAG) && bundleD.size() == 2) {
                bundle = null;
                uriA = uri;
            } else {
                bundleD.remove(MediaDescriptionCompat.DESCRIPTION_KEY_MEDIA_URI);
                bundleD.remove(MediaDescriptionCompat.DESCRIPTION_KEY_NULL_BUNDLE_FLAG);
                bundle = bundleD;
                uriA = uri;
            }
        } else {
            bundle = bundleD;
        }
        if (uriA == null) {
            uriA = b58.a(mediaDescription);
        }
        c58 c58Var = new c58(strG, charSequenceI, charSequenceH, charSequenceC, bitmapE, uriF, bundle, uriA);
        c58Var.x0 = mediaDescription;
        return c58Var;
    }

    public final MediaDescription b() {
        MediaDescription mediaDescription = this.x0;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderB = a58.b();
        a58.n(builderB, this.a);
        a58.p(builderB, this.b);
        a58.o(builderB, this.c);
        a58.j(builderB, this.o);
        a58.l(builderB, this.X);
        a58.m(builderB, this.Y);
        a58.k(builderB, this.Z);
        b58.b(builderB, this.w0);
        MediaDescription mediaDescriptionA = a58.a(builderB);
        this.x0 = mediaDescriptionA;
        return mediaDescriptionA;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.b) + ", " + ((Object) this.c) + ", " + ((Object) this.o);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        b().writeToParcel(parcel, i);
    }
}
