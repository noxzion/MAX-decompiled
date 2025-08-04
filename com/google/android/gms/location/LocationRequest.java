package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.a3g;
import defpackage.ek8;
import defpackage.g3g;
import defpackage.o3;
import defpackage.udf;
import defpackage.x87;
import java.util.Arrays;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final class LocationRequest extends o3 implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new udf(20);
    public final boolean A0;
    public final WorkSource B0;
    public final a3g C0;
    public final long X;
    public final int Y;
    public final float Z;
    public int a;
    public long b;
    public long c;
    public final long o;
    public final boolean w0;
    public long x0;
    public final int y0;
    public final int z0;

    public LocationRequest(int i, long j, long j2, long j3, long j4, long j5, int i2, float f, boolean z, long j6, int i3, int i4, boolean z2, WorkSource workSource, a3g a3gVar) {
        long j7;
        this.a = i;
        if (i == 105) {
            this.b = Long.MAX_VALUE;
            j7 = j;
        } else {
            j7 = j;
            this.b = j7;
        }
        this.c = j2;
        this.o = j3;
        this.X = j4 == Long.MAX_VALUE ? j5 : Math.min(Math.max(1L, j4 - SystemClock.elapsedRealtime()), j5);
        this.Y = i2;
        this.Z = f;
        this.w0 = z;
        this.x0 = j6 != -1 ? j6 : j7;
        this.y0 = i3;
        this.z0 = i4;
        this.A0 = z2;
        this.B0 = workSource;
        this.C0 = a3gVar;
    }

    public static String c(long j) {
        String string;
        if (j == Long.MAX_VALUE) {
            return "∞";
        }
        StringBuilder sb = g3g.b;
        synchronized (sb) {
            sb.setLength(0);
            g3g.a(j, sb);
            string = sb.toString();
        }
        return string;
    }

    public final boolean b() {
        long j = this.o;
        return j > 0 && (j >> 1) >= this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            int i = this.a;
            if (i == locationRequest.a && ((i == 105 || this.b == locationRequest.b) && this.c == locationRequest.c && b() == locationRequest.b() && ((!b() || this.o == locationRequest.o) && this.X == locationRequest.X && this.Y == locationRequest.Y && this.Z == locationRequest.Z && this.w0 == locationRequest.w0 && this.y0 == locationRequest.y0 && this.z0 == locationRequest.z0 && this.A0 == locationRequest.A0 && this.B0.equals(locationRequest.B0) && x87.F(this.C0, locationRequest.C0)))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), this.B0});
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.location.LocationRequest.toString():java.lang.String");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        int i2 = this.a;
        ek8.p0(parcel, 1, 4);
        parcel.writeInt(i2);
        long j = this.b;
        ek8.p0(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.c;
        ek8.p0(parcel, 3, 8);
        parcel.writeLong(j2);
        ek8.p0(parcel, 6, 4);
        parcel.writeInt(this.Y);
        ek8.p0(parcel, 7, 4);
        parcel.writeFloat(this.Z);
        ek8.p0(parcel, 8, 8);
        parcel.writeLong(this.o);
        ek8.p0(parcel, 9, 4);
        parcel.writeInt(this.w0 ? 1 : 0);
        ek8.p0(parcel, 10, 8);
        parcel.writeLong(this.X);
        long j3 = this.x0;
        ek8.p0(parcel, 11, 8);
        parcel.writeLong(j3);
        ek8.p0(parcel, 12, 4);
        parcel.writeInt(this.y0);
        ek8.p0(parcel, 13, 4);
        parcel.writeInt(this.z0);
        ek8.p0(parcel, 15, 4);
        parcel.writeInt(this.A0 ? 1 : 0);
        ek8.j0(parcel, 16, this.B0, i);
        ek8.j0(parcel, 17, this.C0, i);
        ek8.o0(parcel, iN0);
    }

    @Deprecated
    public LocationRequest() {
        this(HttpStatus.SC_PROCESSING, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, false, new WorkSource(), null);
    }
}
