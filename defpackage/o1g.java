package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class o1g implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ o1g(int i) {
        this.a = i;
    }

    public static void a(x86 x86Var, Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        int i2 = x86Var.a;
        ek8.p0(parcel, 1, 4);
        parcel.writeInt(i2);
        ek8.p0(parcel, 2, 4);
        parcel.writeInt(x86Var.b);
        ek8.p0(parcel, 3, 4);
        parcel.writeInt(x86Var.c);
        ek8.k0(parcel, 4, x86Var.o);
        ek8.i0(parcel, 5, x86Var.X);
        ek8.l0(parcel, 6, x86Var.Y, i);
        ek8.g0(parcel, 7, x86Var.Z);
        ek8.j0(parcel, 8, x86Var.w0, i);
        ek8.l0(parcel, 10, x86Var.x0, i);
        ek8.l0(parcel, 11, x86Var.y0, i);
        ek8.p0(parcel, 12, 4);
        parcel.writeInt(x86Var.z0 ? 1 : 0);
        ek8.p0(parcel, 13, 4);
        parcel.writeInt(x86Var.A0);
        boolean z = x86Var.B0;
        ek8.p0(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        ek8.k0(parcel, 15, x86Var.C0);
        ek8.o0(parcel, iN0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        View view;
        switch (this.a) {
            case 0:
                int iE0 = iu7.e0(parcel);
                String strN = null;
                nd3 nd3Var = null;
                int iT = 0;
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < iE0) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        iT = iu7.T(parcel, i);
                    } else if (c == 2) {
                        strN = iu7.n(parcel, i);
                    } else if (c == 3) {
                        pendingIntent = (PendingIntent) iu7.m(parcel, i, PendingIntent.CREATOR);
                    } else if (c != 4) {
                        iu7.Y(parcel, i);
                    } else {
                        nd3Var = (nd3) iu7.m(parcel, i, nd3.CREATOR);
                    }
                }
                iu7.r(parcel, iE0);
                return new Status(iT, strN, pendingIntent, nd3Var);
            case 1:
                return new m2g(parcel.readStrongBinder());
            case 2:
                int iE02 = iu7.e0(parcel);
                LatLng latLng = null;
                boolean zO = false;
                float fQ = 0.0f;
                float fQ2 = 0.0f;
                double d = 0.0d;
                ArrayList arrayListP = null;
                int iT2 = 0;
                int iT3 = 0;
                boolean zO2 = false;
                while (parcel.dataPosition() < iE02) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case 2:
                            latLng = (LatLng) iu7.m(parcel, i2, LatLng.CREATOR);
                            break;
                        case 3:
                            iu7.g0(parcel, i2, 8);
                            d = parcel.readDouble();
                            break;
                        case 4:
                            fQ = iu7.Q(parcel, i2);
                            break;
                        case 5:
                            iT2 = iu7.T(parcel, i2);
                            break;
                        case 6:
                            iT3 = iu7.T(parcel, i2);
                            break;
                        case 7:
                            fQ2 = iu7.Q(parcel, i2);
                            break;
                        case '\b':
                            zO2 = iu7.O(parcel, i2);
                            break;
                        case '\t':
                            zO = iu7.O(parcel, i2);
                            break;
                        case '\n':
                            arrayListP = iu7.p(parcel, i2, fla.CREATOR);
                            break;
                        default:
                            iu7.Y(parcel, i2);
                            break;
                    }
                }
                iu7.r(parcel, iE02);
                my2 my2Var = new my2();
                my2Var.a = latLng;
                my2Var.b = d;
                my2Var.c = fQ;
                my2Var.o = iT2;
                my2Var.X = iT3;
                my2Var.Y = fQ2;
                my2Var.Z = zO2;
                my2Var.w0 = zO;
                my2Var.x0 = arrayListP;
                return my2Var;
            case 3:
                int iE03 = iu7.e0(parcel);
                long jU = -1;
                int iT4 = 0;
                String strN2 = null;
                while (parcel.dataPosition() < iE03) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 1) {
                        strN2 = iu7.n(parcel, i3);
                    } else if (c2 == 2) {
                        iT4 = iu7.T(parcel, i3);
                    } else if (c2 != 3) {
                        iu7.Y(parcel, i3);
                    } else {
                        jU = iu7.U(parcel, i3);
                    }
                }
                iu7.r(parcel, iE03);
                return new ib5(jU, strN2, iT4);
            case 4:
                int iE04 = iu7.e0(parcel);
                String strN3 = "";
                GoogleSignInAccount googleSignInAccount = null;
                String strN4 = "";
                while (parcel.dataPosition() < iE04) {
                    int i4 = parcel.readInt();
                    char c3 = (char) i4;
                    if (c3 == 4) {
                        strN3 = iu7.n(parcel, i4);
                    } else if (c3 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) iu7.m(parcel, i4, GoogleSignInAccount.CREATOR);
                    } else if (c3 != '\b') {
                        iu7.Y(parcel, i4);
                    } else {
                        strN4 = iu7.n(parcel, i4);
                    }
                }
                iu7.r(parcel, iE04);
                SignInAccount signInAccount = new SignInAccount();
                signInAccount.b = googleSignInAccount;
                a24.l(strN3, "8.3 and 8.4 SDKs require non-null email");
                signInAccount.a = strN3;
                a24.l(strN4, "8.3 and 8.4 SDKs require non-null userId");
                signInAccount.c = strN4;
                return signInAccount;
            case 5:
                int iE05 = iu7.e0(parcel);
                String strN5 = null;
                int iT5 = 0;
                while (parcel.dataPosition() < iE05) {
                    int i5 = parcel.readInt();
                    char c4 = (char) i5;
                    if (c4 == 1) {
                        strN5 = iu7.n(parcel, i5);
                    } else if (c4 != 2) {
                        iu7.Y(parcel, i5);
                    } else {
                        iT5 = iu7.T(parcel, i5);
                    }
                }
                iu7.r(parcel, iE05);
                return new f2g(strN5, iT5);
            case 6:
                int iE06 = iu7.e0(parcel);
                IBinder iBinderS = null;
                IBinder iBinderS2 = null;
                PendingIntent pendingIntent2 = null;
                String strN6 = null;
                int iT6 = 0;
                while (parcel.dataPosition() < iE06) {
                    int i6 = parcel.readInt();
                    char c5 = (char) i6;
                    if (c5 == 1) {
                        iT6 = iu7.T(parcel, i6);
                    } else if (c5 == 2) {
                        iBinderS = iu7.S(parcel, i6);
                    } else if (c5 == 3) {
                        iBinderS2 = iu7.S(parcel, i6);
                    } else if (c5 == 4) {
                        pendingIntent2 = (PendingIntent) iu7.m(parcel, i6, PendingIntent.CREATOR);
                    } else if (c5 != 6) {
                        iu7.Y(parcel, i6);
                    } else {
                        strN6 = iu7.n(parcel, i6);
                    }
                }
                iu7.r(parcel, iE06);
                return new d3g(iT6, iBinderS, iBinderS2, pendingIntent2, strN6);
            case 7:
                int iE07 = iu7.e0(parcel);
                long jU2 = Long.MAX_VALUE;
                LocationRequest locationRequest = null;
                ArrayList arrayListP2 = null;
                boolean zO3 = false;
                boolean zO4 = false;
                boolean zO5 = false;
                boolean zO6 = false;
                while (parcel.dataPosition() < iE07) {
                    int i7 = parcel.readInt();
                    char c6 = (char) i7;
                    if (c6 == 1) {
                        locationRequest = (LocationRequest) iu7.m(parcel, i7, LocationRequest.CREATOR);
                    } else if (c6 == 5) {
                        arrayListP2 = iu7.p(parcel, i7, b03.CREATOR);
                    } else if (c6 == '\b') {
                        zO3 = iu7.O(parcel, i7);
                    } else if (c6 != '\t') {
                        switch (c6) {
                            case 11:
                                zO5 = iu7.O(parcel, i7);
                                break;
                            case Protos.Attaches.Attach.PRESENT /* 12 */:
                                zO6 = iu7.O(parcel, i7);
                                break;
                            case '\r':
                                iu7.n(parcel, i7);
                                break;
                            case Protos.Attaches.Attach.LOCATION /* 14 */:
                                jU2 = iu7.U(parcel, i7);
                                break;
                            default:
                                iu7.Y(parcel, i7);
                                break;
                        }
                    } else {
                        zO4 = iu7.O(parcel, i7);
                    }
                }
                iu7.r(parcel, iE07);
                return new e3g(locationRequest, arrayListP2, zO3, zO4, zO5, zO6, jU2);
            case 8:
                int iE08 = iu7.e0(parcel);
                e3g e3gVar = null;
                IBinder iBinderS3 = null;
                IBinder iBinderS4 = null;
                PendingIntent pendingIntent3 = null;
                IBinder iBinderS5 = null;
                String strN7 = null;
                int iT7 = 1;
                while (parcel.dataPosition() < iE08) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 1:
                            iT7 = iu7.T(parcel, i8);
                            break;
                        case 2:
                            e3gVar = (e3g) iu7.m(parcel, i8, e3g.CREATOR);
                            break;
                        case 3:
                            iBinderS3 = iu7.S(parcel, i8);
                            break;
                        case 4:
                            pendingIntent3 = (PendingIntent) iu7.m(parcel, i8, PendingIntent.CREATOR);
                            break;
                        case 5:
                            iBinderS4 = iu7.S(parcel, i8);
                            break;
                        case 6:
                            iBinderS5 = iu7.S(parcel, i8);
                            break;
                        case 7:
                        default:
                            iu7.Y(parcel, i8);
                            break;
                        case '\b':
                            strN7 = iu7.n(parcel, i8);
                            break;
                    }
                }
                iu7.r(parcel, iE08);
                return new f3g(iT7, e3gVar, iBinderS3, iBinderS4, pendingIntent3, iBinderS5, strN7);
            case 9:
                int iE09 = iu7.e0(parcel);
                String strN8 = null;
                String strN9 = null;
                String strN10 = null;
                ArrayList arrayListP3 = null;
                a3g a3gVar = null;
                int iT8 = 0;
                while (parcel.dataPosition() < iE09) {
                    int i9 = parcel.readInt();
                    char c7 = (char) i9;
                    if (c7 == 1) {
                        iT8 = iu7.T(parcel, i9);
                    } else if (c7 == 3) {
                        strN8 = iu7.n(parcel, i9);
                    } else if (c7 == 4) {
                        strN9 = iu7.n(parcel, i9);
                    } else if (c7 == 6) {
                        strN10 = iu7.n(parcel, i9);
                    } else if (c7 == 7) {
                        a3gVar = (a3g) iu7.m(parcel, i9, a3g.CREATOR);
                    } else if (c7 != '\b') {
                        iu7.Y(parcel, i9);
                    } else {
                        arrayListP3 = iu7.p(parcel, i9, ib5.CREATOR);
                    }
                }
                iu7.r(parcel, iE09);
                return new a3g(iT8, strN8, strN9, strN10, arrayListP3, a3gVar);
            case 10:
                int iE010 = iu7.e0(parcel);
                Bundle bundleJ = null;
                ud3 ud3Var = null;
                int iT9 = 0;
                ib5[] ib5VarArr = null;
                while (parcel.dataPosition() < iE010) {
                    int i10 = parcel.readInt();
                    char c8 = (char) i10;
                    if (c8 == 1) {
                        bundleJ = iu7.j(parcel, i10);
                    } else if (c8 == 2) {
                        ib5VarArr = (ib5[]) iu7.o(parcel, i10, ib5.CREATOR);
                    } else if (c8 == 3) {
                        iT9 = iu7.T(parcel, i10);
                    } else if (c8 != 4) {
                        iu7.Y(parcel, i10);
                    } else {
                        ud3Var = (ud3) iu7.m(parcel, i10, ud3.CREATOR);
                    }
                }
                iu7.r(parcel, iE010);
                p4g p4gVar = new p4g();
                p4gVar.a = bundleJ;
                p4gVar.b = ib5VarArr;
                p4gVar.c = iT9;
                p4gVar.o = ud3Var;
                return p4gVar;
            case 11:
                int iE011 = iu7.e0(parcel);
                ofc ofcVar = null;
                int[] iArrCreateIntArray = null;
                int[] iArrCreateIntArray2 = null;
                boolean zO7 = false;
                boolean zO8 = false;
                int iT10 = 0;
                while (parcel.dataPosition() < iE011) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            ofcVar = (ofc) iu7.m(parcel, i11, ofc.CREATOR);
                            break;
                        case 2:
                            zO7 = iu7.O(parcel, i11);
                            break;
                        case 3:
                            zO8 = iu7.O(parcel, i11);
                            break;
                        case 4:
                            int iV = iu7.V(parcel, i11);
                            int iDataPosition = parcel.dataPosition();
                            if (iV != 0) {
                                iArrCreateIntArray = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition + iV);
                                break;
                            } else {
                                iArrCreateIntArray = null;
                                break;
                            }
                        case 5:
                            iT10 = iu7.T(parcel, i11);
                            break;
                        case 6:
                            int iV2 = iu7.V(parcel, i11);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iV2 != 0) {
                                iArrCreateIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition2 + iV2);
                                break;
                            } else {
                                iArrCreateIntArray2 = null;
                                break;
                            }
                        default:
                            iu7.Y(parcel, i11);
                            break;
                    }
                }
                iu7.r(parcel, iE011);
                return new ud3(ofcVar, zO7, zO8, iArrCreateIntArray, iT10, iArrCreateIntArray2);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                int iE012 = iu7.e0(parcel);
                Status status = null;
                while (parcel.dataPosition() < iE012) {
                    int i12 = parcel.readInt();
                    if (((char) i12) != 1) {
                        iu7.Y(parcel, i12);
                    } else {
                        status = (Status) iu7.m(parcel, i12, Status.CREATOR);
                    }
                }
                iu7.r(parcel, iE012);
                return new y4g(status);
            case 13:
                int iE013 = iu7.e0(parcel);
                LatLng latLng2 = null;
                LatLng latLng3 = null;
                while (parcel.dataPosition() < iE013) {
                    int i13 = parcel.readInt();
                    char c9 = (char) i13;
                    if (c9 == 2) {
                        latLng2 = (LatLng) iu7.m(parcel, i13, LatLng.CREATOR);
                    } else if (c9 != 3) {
                        iu7.Y(parcel, i13);
                    } else {
                        latLng3 = (LatLng) iu7.m(parcel, i13, LatLng.CREATOR);
                    }
                }
                iu7.r(parcel, iE013);
                return new LatLngBounds(latLng2, latLng3);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                int iE014 = iu7.e0(parcel);
                Scope[] scopeArr = x86.D0;
                Bundle bundle = new Bundle();
                ib5[] ib5VarArr2 = x86.E0;
                ib5[] ib5VarArr3 = ib5VarArr2;
                String strN11 = null;
                IBinder iBinderS6 = null;
                Account account = null;
                String strN12 = null;
                int iT11 = 0;
                int iT12 = 0;
                int iT13 = 0;
                boolean zO9 = false;
                int iT14 = 0;
                boolean zO10 = false;
                while (parcel.dataPosition() < iE014) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            iT11 = iu7.T(parcel, i14);
                            break;
                        case 2:
                            iT12 = iu7.T(parcel, i14);
                            break;
                        case 3:
                            iT13 = iu7.T(parcel, i14);
                            break;
                        case 4:
                            strN11 = iu7.n(parcel, i14);
                            break;
                        case 5:
                            iBinderS6 = iu7.S(parcel, i14);
                            break;
                        case 6:
                            scopeArr = (Scope[]) iu7.o(parcel, i14, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = iu7.j(parcel, i14);
                            break;
                        case '\b':
                            account = (Account) iu7.m(parcel, i14, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            iu7.Y(parcel, i14);
                            break;
                        case '\n':
                            ib5VarArr2 = (ib5[]) iu7.o(parcel, i14, ib5.CREATOR);
                            break;
                        case 11:
                            ib5VarArr3 = (ib5[]) iu7.o(parcel, i14, ib5.CREATOR);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            zO9 = iu7.O(parcel, i14);
                            break;
                        case '\r':
                            iT14 = iu7.T(parcel, i14);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            zO10 = iu7.O(parcel, i14);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            strN12 = iu7.n(parcel, i14);
                            break;
                    }
                }
                iu7.r(parcel, iE014);
                return new x86(iT11, iT12, iT13, strN11, iBinderS6, scopeArr, bundle, account, ib5VarArr2, ib5VarArr3, zO9, iT14, zO10, strN12);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                int iE015 = iu7.e0(parcel);
                double d2 = 0.0d;
                double d3 = 0.0d;
                while (parcel.dataPosition() < iE015) {
                    int i15 = parcel.readInt();
                    char c10 = (char) i15;
                    if (c10 == 2) {
                        iu7.g0(parcel, i15, 8);
                        d2 = parcel.readDouble();
                    } else if (c10 != 3) {
                        iu7.Y(parcel, i15);
                    } else {
                        iu7.g0(parcel, i15, 8);
                        d3 = parcel.readDouble();
                    }
                }
                iu7.r(parcel, iE015);
                return new LatLng(d2, d3);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                int iE016 = iu7.e0(parcel);
                String strN13 = null;
                while (parcel.dataPosition() < iE016) {
                    int i16 = parcel.readInt();
                    if (((char) i16) != 2) {
                        iu7.Y(parcel, i16);
                    } else {
                        strN13 = iu7.n(parcel, i16);
                    }
                }
                iu7.r(parcel, iE016);
                return new tt7(strN13);
            case LangUtils.HASH_SEED /* 17 */:
                int iE017 = iu7.e0(parcel);
                boolean zO11 = false;
                boolean zO12 = false;
                boolean zO13 = false;
                int iT15 = 0;
                int iT16 = 0;
                float fQ3 = 1.0f;
                float fQ4 = 0.5f;
                LatLng latLng4 = null;
                String strN14 = null;
                String strN15 = null;
                IBinder iBinderS7 = null;
                float fQ5 = 0.0f;
                float fQ6 = 0.0f;
                IBinder iBinderS8 = null;
                float fQ7 = 0.0f;
                float fQ8 = 0.0f;
                float fQ9 = 0.0f;
                String strN16 = null;
                float fQ10 = 0.0f;
                while (parcel.dataPosition() < iE017) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 2:
                            latLng4 = (LatLng) iu7.m(parcel, i17, LatLng.CREATOR);
                            break;
                        case 3:
                            strN14 = iu7.n(parcel, i17);
                            break;
                        case 4:
                            strN15 = iu7.n(parcel, i17);
                            break;
                        case 5:
                            iBinderS7 = iu7.S(parcel, i17);
                            break;
                        case 6:
                            fQ5 = iu7.Q(parcel, i17);
                            break;
                        case 7:
                            fQ6 = iu7.Q(parcel, i17);
                            break;
                        case '\b':
                            zO11 = iu7.O(parcel, i17);
                            break;
                        case '\t':
                            zO12 = iu7.O(parcel, i17);
                            break;
                        case '\n':
                            zO13 = iu7.O(parcel, i17);
                            break;
                        case 11:
                            fQ7 = iu7.Q(parcel, i17);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            fQ4 = iu7.Q(parcel, i17);
                            break;
                        case '\r':
                            fQ8 = iu7.Q(parcel, i17);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            fQ3 = iu7.Q(parcel, i17);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            fQ9 = iu7.Q(parcel, i17);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        default:
                            iu7.Y(parcel, i17);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            iT15 = iu7.T(parcel, i17);
                            break;
                        case 18:
                            iBinderS8 = iu7.S(parcel, i17);
                            break;
                        case 19:
                            iT16 = iu7.T(parcel, i17);
                            break;
                        case 20:
                            strN16 = iu7.n(parcel, i17);
                            break;
                        case 21:
                            fQ10 = iu7.Q(parcel, i17);
                            break;
                    }
                }
                iu7.r(parcel, iE017);
                cv7 cv7Var = new cv7();
                cv7Var.X = 0.5f;
                cv7Var.Y = 1.0f;
                cv7Var.w0 = true;
                cv7Var.x0 = false;
                cv7Var.y0 = 0.0f;
                cv7Var.z0 = 0.5f;
                cv7Var.A0 = 0.0f;
                cv7Var.B0 = 1.0f;
                cv7Var.D0 = 0;
                cv7Var.a = latLng4;
                cv7Var.b = strN14;
                cv7Var.c = strN15;
                if (iBinderS7 == null) {
                    view = null;
                    cv7Var.o = null;
                } else {
                    view = null;
                    cv7Var.o = new lhd(ks9.K0(iBinderS7));
                }
                cv7Var.X = fQ5;
                cv7Var.Y = fQ6;
                cv7Var.Z = zO11;
                cv7Var.w0 = zO12;
                cv7Var.x0 = zO13;
                cv7Var.y0 = fQ7;
                cv7Var.z0 = fQ4;
                cv7Var.A0 = fQ8;
                cv7Var.B0 = fQ3;
                cv7Var.C0 = fQ9;
                cv7Var.F0 = iT16;
                cv7Var.D0 = iT15;
                un6 un6VarK0 = ks9.K0(iBinderS8);
                cv7Var.E0 = un6VarK0 == null ? view : (View) ks9.L0(un6VarK0);
                cv7Var.G0 = strN16;
                cv7Var.H0 = fQ10;
                return cv7Var;
            case 18:
                int iE018 = iu7.e0(parcel);
                Float fR = null;
                int iT17 = 0;
                while (parcel.dataPosition() < iE018) {
                    int i18 = parcel.readInt();
                    char c11 = (char) i18;
                    if (c11 == 2) {
                        iT17 = iu7.T(parcel, i18);
                    } else if (c11 != 3) {
                        iu7.Y(parcel, i18);
                    } else {
                        fR = iu7.R(parcel, i18);
                    }
                }
                iu7.r(parcel, iE018);
                return new fla(iT17, fR);
            case 19:
                int iE019 = iu7.e0(parcel);
                ArrayList arrayListP4 = null;
                kw1 kw1Var = null;
                kw1 kw1Var2 = null;
                ArrayList arrayListP5 = null;
                ArrayList arrayListP6 = null;
                int iT18 = 0;
                boolean zO14 = false;
                boolean zO15 = false;
                boolean zO16 = false;
                int iT19 = 0;
                float fQ11 = 0.0f;
                float fQ12 = 0.0f;
                while (parcel.dataPosition() < iE019) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 2:
                            arrayListP4 = iu7.p(parcel, i19, LatLng.CREATOR);
                            break;
                        case 3:
                            fQ11 = iu7.Q(parcel, i19);
                            break;
                        case 4:
                            iT18 = iu7.T(parcel, i19);
                            break;
                        case 5:
                            fQ12 = iu7.Q(parcel, i19);
                            break;
                        case 6:
                            zO14 = iu7.O(parcel, i19);
                            break;
                        case 7:
                            zO15 = iu7.O(parcel, i19);
                            break;
                        case '\b':
                            zO16 = iu7.O(parcel, i19);
                            break;
                        case '\t':
                            kw1Var = (kw1) iu7.m(parcel, i19, kw1.CREATOR);
                            break;
                        case '\n':
                            kw1Var2 = (kw1) iu7.m(parcel, i19, kw1.CREATOR);
                            break;
                        case 11:
                            iT19 = iu7.T(parcel, i19);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            arrayListP5 = iu7.p(parcel, i19, fla.CREATOR);
                            break;
                        case '\r':
                            arrayListP6 = iu7.p(parcel, i19, v0e.CREATOR);
                            break;
                        default:
                            iu7.Y(parcel, i19);
                            break;
                    }
                }
                iu7.r(parcel, iE019);
                return new b0b(arrayListP4, fQ11, iT18, fQ12, zO14, zO15, zO16, kw1Var, kw1Var2, iT19, arrayListP5, arrayListP6);
            case 20:
                int iE020 = iu7.e0(parcel);
                IBinder iBinderS9 = null;
                while (parcel.dataPosition() < iE020) {
                    int i20 = parcel.readInt();
                    if (((char) i20) != 2) {
                        iu7.Y(parcel, i20);
                    } else {
                        iBinderS9 = iu7.S(parcel, i20);
                    }
                }
                iu7.r(parcel, iE020);
                return new ood(iBinderS9);
            default:
                int iE021 = iu7.e0(parcel);
                String strN17 = null;
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < iE021) {
                    int i21 = parcel.readInt();
                    char c12 = (char) i21;
                    if (c12 == 2) {
                        strN17 = iu7.n(parcel, i21);
                    } else if (c12 != 5) {
                        iu7.Y(parcel, i21);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) iu7.m(parcel, i21, GoogleSignInOptions.CREATOR);
                    }
                }
                iu7.r(parcel, iE021);
                return new SignInConfiguration(strN17, googleSignInOptions);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new Status[i];
            case 1:
                return new m2g[i];
            case 2:
                return new my2[i];
            case 3:
                return new ib5[i];
            case 4:
                return new SignInAccount[i];
            case 5:
                return new f2g[i];
            case 6:
                return new d3g[i];
            case 7:
                return new e3g[i];
            case 8:
                return new f3g[i];
            case 9:
                return new a3g[i];
            case 10:
                return new p4g[i];
            case 11:
                return new ud3[i];
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new y4g[i];
            case 13:
                return new LatLngBounds[i];
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new x86[i];
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new LatLng[i];
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new tt7[i];
            case LangUtils.HASH_SEED /* 17 */:
                return new cv7[i];
            case 18:
                return new fla[i];
            case 19:
                return new b0b[i];
            case 20:
                return new ood[i];
            default:
                return new SignInConfiguration[i];
        }
    }
}
