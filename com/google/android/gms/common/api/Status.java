package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.ek8;
import defpackage.mn;
import defpackage.nd3;
import defpackage.o1g;
import defpackage.o3;
import defpackage.occ;
import defpackage.wn6;
import defpackage.x87;
import java.util.Arrays;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class Status extends o3 implements occ, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final nd3 o;
    public static final Status X = new Status(0, null, null, null);
    public static final Status Y = new Status(14, null, null, null);
    public static final Status Z = new Status(8, null, null, null);
    public static final Status w0 = new Status(15, null, null, null);
    public static final Status x0 = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new o1g(0);

    public Status(int i, String str, PendingIntent pendingIntent, nd3 nd3Var) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.o = nd3Var;
    }

    @Override // defpackage.occ
    public final Status a() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && x87.F(this.b, status.b) && x87.F(this.c, status.c) && x87.F(this.o, status.o);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.o});
    }

    public final String toString() {
        mn mnVar = new mn(this);
        String strH = this.b;
        if (strH == null) {
            int i = this.a;
            switch (i) {
                case -1:
                    strH = "SUCCESS_CACHE";
                    break;
                case 0:
                    strH = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case Protos.Attaches.Attach.PRESENT /* 12 */:
                default:
                    strH = wn6.h(i, "unknown status code: ");
                    break;
                case 2:
                    strH = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strH = "SERVICE_DISABLED";
                    break;
                case 4:
                    strH = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strH = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strH = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strH = "NETWORK_ERROR";
                    break;
                case 8:
                    strH = "INTERNAL_ERROR";
                    break;
                case 10:
                    strH = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strH = "ERROR";
                    break;
                case Protos.Attaches.Attach.LOCATION /* 14 */:
                    strH = "INTERRUPTED";
                    break;
                case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                    strH = "TIMEOUT";
                    break;
                case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                    strH = "CANCELED";
                    break;
                case LangUtils.HASH_SEED /* 17 */:
                    strH = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strH = "DEAD_CLIENT";
                    break;
                case 19:
                    strH = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strH = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strH = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strH = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        mnVar.r(strH, "statusCode");
        mnVar.r(this.c, "resolution");
        return mnVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        ek8.p0(parcel, 1, 4);
        parcel.writeInt(this.a);
        ek8.k0(parcel, 2, this.b);
        ek8.j0(parcel, 3, this.c, i);
        ek8.j0(parcel, 4, this.o, i);
        ek8.o0(parcel, iN0);
    }
}
