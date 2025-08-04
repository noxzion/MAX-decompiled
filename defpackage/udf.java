package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import java.util.List;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class udf implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ udf(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new ydf(parcel);
            case 1:
                int iE0 = iu7.e0(parcel);
                Bundle bundleJ = null;
                int iT = 0;
                int iT2 = 0;
                while (parcel.dataPosition() < iE0) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        iT = iu7.T(parcel, i);
                    } else if (c == 2) {
                        iT2 = iu7.T(parcel, i);
                    } else if (c != 3) {
                        iu7.Y(parcel, i);
                    } else {
                        bundleJ = iu7.j(parcel, i);
                    }
                }
                iu7.r(parcel, iE0);
                return new ya6(iT, iT2, bundleJ);
            case 2:
                int iE02 = iu7.e0(parcel);
                String strN = null;
                int iT3 = 0;
                while (parcel.dataPosition() < iE02) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 1) {
                        iT3 = iu7.T(parcel, i2);
                    } else if (c2 != 2) {
                        iu7.Y(parcel, i2);
                    } else {
                        strN = iu7.n(parcel, i2);
                    }
                }
                iu7.r(parcel, iE02);
                return new b03(iT3, strN);
            case 3:
                int iE03 = iu7.e0(parcel);
                ArrayList arrayListP = null;
                int iT4 = 0;
                while (parcel.dataPosition() < iE03) {
                    int i3 = parcel.readInt();
                    char c3 = (char) i3;
                    if (c3 == 1) {
                        iT4 = iu7.T(parcel, i3);
                    } else if (c3 != 2) {
                        iu7.Y(parcel, i3);
                    } else {
                        arrayListP = iu7.p(parcel, i3, t39.CREATOR);
                    }
                }
                iu7.r(parcel, iE03);
                return new ree(iT4, arrayListP);
            case 4:
                int iE04 = iu7.e0(parcel);
                Intent intent = null;
                int iT5 = 0;
                int iT6 = 0;
                while (parcel.dataPosition() < iE04) {
                    int i4 = parcel.readInt();
                    char c4 = (char) i4;
                    if (c4 == 1) {
                        iT5 = iu7.T(parcel, i4);
                    } else if (c4 == 2) {
                        iT6 = iu7.T(parcel, i4);
                    } else if (c4 != 3) {
                        iu7.Y(parcel, i4);
                    } else {
                        intent = (Intent) iu7.m(parcel, i4, Intent.CREATOR);
                    }
                }
                iu7.r(parcel, iE04);
                return new xyf(iT5, iT6, intent);
            case 5:
                int iE05 = iu7.e0(parcel);
                String strN2 = null;
                String strN3 = null;
                String strN4 = null;
                String strN5 = null;
                Uri uri = null;
                String strN6 = null;
                String strN7 = null;
                ArrayList arrayListP2 = null;
                String strN8 = null;
                String strN9 = null;
                long jU = 0;
                int iT7 = 0;
                while (parcel.dataPosition() < iE05) {
                    int i5 = parcel.readInt();
                    switch ((char) i5) {
                        case 1:
                            iT7 = iu7.T(parcel, i5);
                            break;
                        case 2:
                            strN2 = iu7.n(parcel, i5);
                            break;
                        case 3:
                            strN3 = iu7.n(parcel, i5);
                            break;
                        case 4:
                            strN4 = iu7.n(parcel, i5);
                            break;
                        case 5:
                            strN5 = iu7.n(parcel, i5);
                            break;
                        case 6:
                            uri = (Uri) iu7.m(parcel, i5, Uri.CREATOR);
                            break;
                        case 7:
                            strN6 = iu7.n(parcel, i5);
                            break;
                        case '\b':
                            jU = iu7.U(parcel, i5);
                            break;
                        case '\t':
                            strN7 = iu7.n(parcel, i5);
                            break;
                        case '\n':
                            arrayListP2 = iu7.p(parcel, i5, Scope.CREATOR);
                            break;
                        case 11:
                            strN8 = iu7.n(parcel, i5);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            strN9 = iu7.n(parcel, i5);
                            break;
                        default:
                            iu7.Y(parcel, i5);
                            break;
                    }
                }
                iu7.r(parcel, iE05);
                return new GoogleSignInAccount(iT7, strN2, strN3, strN4, strN5, uri, strN6, jU, strN7, arrayListP2, strN8, strN9);
            case 6:
                int iE06 = iu7.e0(parcel);
                ArrayList arrayListP3 = null;
                ArrayList arrayListP4 = null;
                Account account = null;
                String strN10 = null;
                String strN11 = null;
                String strN12 = null;
                int iT8 = 0;
                boolean zO = false;
                boolean zO2 = false;
                boolean zO3 = false;
                while (parcel.dataPosition() < iE06) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 1:
                            iT8 = iu7.T(parcel, i6);
                            break;
                        case 2:
                            arrayListP4 = iu7.p(parcel, i6, Scope.CREATOR);
                            break;
                        case 3:
                            account = (Account) iu7.m(parcel, i6, Account.CREATOR);
                            break;
                        case 4:
                            zO = iu7.O(parcel, i6);
                            break;
                        case 5:
                            zO2 = iu7.O(parcel, i6);
                            break;
                        case 6:
                            zO3 = iu7.O(parcel, i6);
                            break;
                        case 7:
                            strN10 = iu7.n(parcel, i6);
                            break;
                        case '\b':
                            strN11 = iu7.n(parcel, i6);
                            break;
                        case '\t':
                            arrayListP3 = iu7.p(parcel, i6, ya6.CREATOR);
                            break;
                        case '\n':
                            strN12 = iu7.n(parcel, i6);
                            break;
                        default:
                            iu7.Y(parcel, i6);
                            break;
                    }
                }
                iu7.r(parcel, iE06);
                return new GoogleSignInOptions(iT8, arrayListP4, account, zO, zO2, zO3, strN10, strN11, GoogleSignInOptions.c(arrayListP3), strN12);
            case 7:
                int iE07 = iu7.e0(parcel);
                ArrayList<String> arrayList = null;
                String strN13 = null;
                while (parcel.dataPosition() < iE07) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 1) {
                        int iV = iu7.V(parcel, i7);
                        int iDataPosition = parcel.dataPosition();
                        if (iV == 0) {
                            arrayList = null;
                        } else {
                            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(iDataPosition + iV);
                            arrayList = arrayListCreateStringArrayList;
                        }
                    } else if (c5 != 2) {
                        iu7.Y(parcel, i7);
                    } else {
                        strN13 = iu7.n(parcel, i7);
                    }
                }
                iu7.r(parcel, iE07);
                return new f0g(strN13, arrayList);
            case 8:
                int iE08 = iu7.e0(parcel);
                nd3 nd3Var = null;
                int iT9 = 0;
                q0g q0gVar = null;
                while (parcel.dataPosition() < iE08) {
                    int i8 = parcel.readInt();
                    char c6 = (char) i8;
                    if (c6 == 1) {
                        iT9 = iu7.T(parcel, i8);
                    } else if (c6 == 2) {
                        nd3Var = (nd3) iu7.m(parcel, i8, nd3.CREATOR);
                    } else if (c6 != 3) {
                        iu7.Y(parcel, i8);
                    } else {
                        q0gVar = (q0g) iu7.m(parcel, i8, q0g.CREATOR);
                    }
                }
                iu7.r(parcel, iE08);
                return new k0g(iT9, nd3Var, q0gVar);
            case 9:
                int iE09 = iu7.e0(parcel);
                int iT10 = -1;
                int iT11 = 0;
                int iT12 = 0;
                int iT13 = 0;
                int iT14 = 0;
                String strN14 = null;
                String strN15 = null;
                long jU2 = 0;
                long jU3 = 0;
                while (parcel.dataPosition() < iE09) {
                    int i9 = parcel.readInt();
                    switch ((char) i9) {
                        case 1:
                            iT11 = iu7.T(parcel, i9);
                            break;
                        case 2:
                            iT12 = iu7.T(parcel, i9);
                            break;
                        case 3:
                            iT13 = iu7.T(parcel, i9);
                            break;
                        case 4:
                            jU2 = iu7.U(parcel, i9);
                            break;
                        case 5:
                            jU3 = iu7.U(parcel, i9);
                            break;
                        case 6:
                            strN14 = iu7.n(parcel, i9);
                            break;
                        case 7:
                            strN15 = iu7.n(parcel, i9);
                            break;
                        case '\b':
                            iT14 = iu7.T(parcel, i9);
                            break;
                        case '\t':
                            iT10 = iu7.T(parcel, i9);
                            break;
                        default:
                            iu7.Y(parcel, i9);
                            break;
                    }
                }
                iu7.r(parcel, iE09);
                return new t39(iT11, iT12, iT13, jU2, jU3, strN14, strN15, iT14, iT10);
            case 10:
                int iE010 = iu7.e0(parcel);
                Account account2 = null;
                int iT15 = 0;
                int iT16 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < iE010) {
                    int i10 = parcel.readInt();
                    char c7 = (char) i10;
                    if (c7 == 1) {
                        iT15 = iu7.T(parcel, i10);
                    } else if (c7 == 2) {
                        account2 = (Account) iu7.m(parcel, i10, Account.CREATOR);
                    } else if (c7 == 3) {
                        iT16 = iu7.T(parcel, i10);
                    } else if (c7 != 4) {
                        iu7.Y(parcel, i10);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) iu7.m(parcel, i10, GoogleSignInAccount.CREATOR);
                    }
                }
                iu7.r(parcel, iE010);
                return new p0g(iT15, account2, iT16, googleSignInAccount);
            case 11:
                int iE011 = iu7.e0(parcel);
                int iT17 = 0;
                boolean zO4 = false;
                boolean zO5 = false;
                IBinder iBinderS = null;
                nd3 nd3Var2 = null;
                while (parcel.dataPosition() < iE011) {
                    int i11 = parcel.readInt();
                    char c8 = (char) i11;
                    if (c8 == 1) {
                        iT17 = iu7.T(parcel, i11);
                    } else if (c8 == 2) {
                        iBinderS = iu7.S(parcel, i11);
                    } else if (c8 == 3) {
                        nd3Var2 = (nd3) iu7.m(parcel, i11, nd3.CREATOR);
                    } else if (c8 == 4) {
                        zO4 = iu7.O(parcel, i11);
                    } else if (c8 != 5) {
                        iu7.Y(parcel, i11);
                    } else {
                        zO5 = iu7.O(parcel, i11);
                    }
                }
                iu7.r(parcel, iE011);
                return new q0g(iT17, iBinderS, nd3Var2, zO4, zO5);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                int iE012 = iu7.e0(parcel);
                float fQ = 0.0f;
                float fQ2 = 0.0f;
                LatLng latLng = null;
                float fQ3 = 0.0f;
                while (parcel.dataPosition() < iE012) {
                    int i12 = parcel.readInt();
                    char c9 = (char) i12;
                    if (c9 == 2) {
                        latLng = (LatLng) iu7.m(parcel, i12, LatLng.CREATOR);
                    } else if (c9 == 3) {
                        fQ = iu7.Q(parcel, i12);
                    } else if (c9 == 4) {
                        fQ3 = iu7.Q(parcel, i12);
                    } else if (c9 != 5) {
                        iu7.Y(parcel, i12);
                    } else {
                        fQ2 = iu7.Q(parcel, i12);
                    }
                }
                iu7.r(parcel, iE012);
                return new CameraPosition(latLng, fQ, fQ3, fQ2);
            case 13:
                int iE013 = iu7.e0(parcel);
                Intent intent2 = null;
                while (parcel.dataPosition() < iE013) {
                    int i13 = parcel.readInt();
                    if (((char) i13) != 1) {
                        iu7.Y(parcel, i13);
                    } else {
                        intent2 = (Intent) iu7.m(parcel, i13, Intent.CREATOR);
                    }
                }
                iu7.r(parcel, iE013);
                return new h13(intent2);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                int iE014 = iu7.e0(parcel);
                String strN16 = null;
                int iT18 = 0;
                while (parcel.dataPosition() < iE014) {
                    int i14 = parcel.readInt();
                    char c10 = (char) i14;
                    if (c10 == 1) {
                        iT18 = iu7.T(parcel, i14);
                    } else if (c10 != 2) {
                        iu7.Y(parcel, i14);
                    } else {
                        strN16 = iu7.n(parcel, i14);
                    }
                }
                iu7.r(parcel, iE014);
                return new Scope(iT18, strN16);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                int iE015 = iu7.e0(parcel);
                a3g a3gVar = null;
                int iT19 = 0;
                boolean zO6 = false;
                long jU4 = Long.MAX_VALUE;
                while (parcel.dataPosition() < iE015) {
                    int i15 = parcel.readInt();
                    char c11 = (char) i15;
                    if (c11 == 1) {
                        jU4 = iu7.U(parcel, i15);
                    } else if (c11 == 2) {
                        iT19 = iu7.T(parcel, i15);
                    } else if (c11 == 3) {
                        zO6 = iu7.O(parcel, i15);
                    } else if (c11 != 5) {
                        iu7.Y(parcel, i15);
                    } else {
                        a3gVar = (a3g) iu7.m(parcel, i15, a3g.CREATOR);
                    }
                }
                iu7.r(parcel, iE015);
                return new i97(jU4, iT19, zO6, a3gVar);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                int iE016 = iu7.e0(parcel);
                h1g[] h1gVarArr = null;
                long jU5 = 0;
                int iT20 = 1;
                int iT21 = 1;
                int iT22 = 1000;
                while (parcel.dataPosition() < iE016) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            iT20 = iu7.T(parcel, i16);
                            break;
                        case 2:
                            iT21 = iu7.T(parcel, i16);
                            break;
                        case 3:
                            jU5 = iu7.U(parcel, i16);
                            break;
                        case 4:
                            iT22 = iu7.T(parcel, i16);
                            break;
                        case 5:
                            h1gVarArr = (h1g[]) iu7.o(parcel, i16, h1g.CREATOR);
                            break;
                        case 6:
                            iu7.O(parcel, i16);
                            break;
                        default:
                            iu7.Y(parcel, i16);
                            break;
                    }
                }
                iu7.r(parcel, iE016);
                return new LocationAvailability(iT22, iT20, iT21, jU5, h1gVarArr);
            case LangUtils.HASH_SEED /* 17 */:
                int iE017 = iu7.e0(parcel);
                int iT23 = 0;
                int iT24 = 0;
                byte bP = -1;
                byte bP2 = -1;
                CameraPosition cameraPosition = null;
                byte bP3 = -1;
                byte bP4 = -1;
                byte bP5 = -1;
                byte bP6 = -1;
                byte bP7 = -1;
                byte bP8 = -1;
                byte bP9 = -1;
                byte bP10 = -1;
                byte bP11 = -1;
                byte bP12 = -1;
                Float fR = null;
                Float fR2 = null;
                LatLngBounds latLngBounds = null;
                Integer numValueOf = null;
                String strN17 = null;
                while (parcel.dataPosition() < iE017) {
                    int i17 = parcel.readInt();
                    switch ((char) i17) {
                        case 2:
                            bP = iu7.P(parcel, i17);
                            break;
                        case 3:
                            bP2 = iu7.P(parcel, i17);
                            break;
                        case 4:
                            iT23 = iu7.T(parcel, i17);
                            break;
                        case 5:
                            cameraPosition = (CameraPosition) iu7.m(parcel, i17, CameraPosition.CREATOR);
                            break;
                        case 6:
                            bP3 = iu7.P(parcel, i17);
                            break;
                        case 7:
                            bP4 = iu7.P(parcel, i17);
                            break;
                        case '\b':
                            bP5 = iu7.P(parcel, i17);
                            break;
                        case '\t':
                            bP6 = iu7.P(parcel, i17);
                            break;
                        case '\n':
                            bP7 = iu7.P(parcel, i17);
                            break;
                        case 11:
                            bP8 = iu7.P(parcel, i17);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            bP9 = iu7.P(parcel, i17);
                            break;
                        case '\r':
                        case 22:
                        default:
                            iu7.Y(parcel, i17);
                            break;
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                            bP10 = iu7.P(parcel, i17);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            bP11 = iu7.P(parcel, i17);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            fR = iu7.R(parcel, i17);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            fR2 = iu7.R(parcel, i17);
                            break;
                        case 18:
                            latLngBounds = (LatLngBounds) iu7.m(parcel, i17, LatLngBounds.CREATOR);
                            break;
                        case 19:
                            bP12 = iu7.P(parcel, i17);
                            break;
                        case 20:
                            int iV2 = iu7.V(parcel, i17);
                            if (iV2 != 0) {
                                iu7.f0(parcel, iV2);
                                numValueOf = Integer.valueOf(parcel.readInt());
                                break;
                            } else {
                                numValueOf = null;
                                break;
                            }
                        case 21:
                            strN17 = iu7.n(parcel, i17);
                            break;
                        case 23:
                            iT24 = iu7.T(parcel, i17);
                            break;
                    }
                }
                iu7.r(parcel, iE017);
                GoogleMapOptions googleMapOptions = new GoogleMapOptions();
                googleMapOptions.c = -1;
                googleMapOptions.C0 = null;
                googleMapOptions.D0 = null;
                googleMapOptions.E0 = null;
                googleMapOptions.G0 = null;
                googleMapOptions.H0 = null;
                googleMapOptions.a = jjd.X(bP);
                googleMapOptions.b = jjd.X(bP2);
                googleMapOptions.c = iT23;
                googleMapOptions.o = cameraPosition;
                googleMapOptions.X = jjd.X(bP3);
                googleMapOptions.Y = jjd.X(bP4);
                googleMapOptions.Z = jjd.X(bP5);
                googleMapOptions.w0 = jjd.X(bP6);
                googleMapOptions.x0 = jjd.X(bP7);
                googleMapOptions.y0 = jjd.X(bP8);
                googleMapOptions.z0 = jjd.X(bP9);
                googleMapOptions.A0 = jjd.X(bP10);
                googleMapOptions.B0 = jjd.X(bP11);
                googleMapOptions.C0 = fR;
                googleMapOptions.D0 = fR2;
                googleMapOptions.E0 = latLngBounds;
                googleMapOptions.F0 = jjd.X(bP12);
                googleMapOptions.G0 = numValueOf;
                googleMapOptions.H0 = strN17;
                googleMapOptions.I0 = iT24;
                return googleMapOptions;
            case 18:
                int iE018 = iu7.e0(parcel);
                ood oodVar = null;
                int iT25 = 0;
                int iT26 = 0;
                boolean zO7 = false;
                float fQ4 = 0.0f;
                while (parcel.dataPosition() < iE018) {
                    int i18 = parcel.readInt();
                    char c12 = (char) i18;
                    if (c12 == 2) {
                        fQ4 = iu7.Q(parcel, i18);
                    } else if (c12 == 3) {
                        iT25 = iu7.T(parcel, i18);
                    } else if (c12 == 4) {
                        iT26 = iu7.T(parcel, i18);
                    } else if (c12 == 5) {
                        zO7 = iu7.O(parcel, i18);
                    } else if (c12 != 6) {
                        iu7.Y(parcel, i18);
                    } else {
                        oodVar = (ood) iu7.m(parcel, i18, ood.CREATOR);
                    }
                }
                iu7.r(parcel, iE018);
                return new s0e(fQ4, iT25, iT26, zO7, oodVar);
            case 19:
                int iE019 = iu7.e0(parcel);
                double d = 0.0d;
                s0e s0eVar = null;
                while (parcel.dataPosition() < iE019) {
                    int i19 = parcel.readInt();
                    char c13 = (char) i19;
                    if (c13 == 2) {
                        s0eVar = (s0e) iu7.m(parcel, i19, s0e.CREATOR);
                    } else if (c13 != 3) {
                        iu7.Y(parcel, i19);
                    } else {
                        iu7.g0(parcel, i19, 8);
                        d = parcel.readDouble();
                    }
                }
                iu7.r(parcel, iE019);
                return new v0e(s0eVar, d);
            case 20:
                int iE020 = iu7.e0(parcel);
                WorkSource workSource = new WorkSource();
                a3g a3gVar2 = null;
                boolean zO8 = false;
                int iT27 = 0;
                int iT28 = 0;
                boolean zO9 = false;
                long jU6 = -1;
                float fQ5 = 0.0f;
                int iT29 = Integer.MAX_VALUE;
                long jU7 = Long.MAX_VALUE;
                long jU8 = Long.MAX_VALUE;
                long jU9 = 0;
                long jU10 = 600000;
                long jU11 = 3600000;
                int iT30 = 102;
                while (parcel.dataPosition() < iE020) {
                    int i20 = parcel.readInt();
                    switch ((char) i20) {
                        case 1:
                            iT30 = iu7.T(parcel, i20);
                            break;
                        case 2:
                            jU11 = iu7.U(parcel, i20);
                            break;
                        case 3:
                            jU10 = iu7.U(parcel, i20);
                            break;
                        case 4:
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                        default:
                            iu7.Y(parcel, i20);
                            break;
                        case 5:
                            jU7 = iu7.U(parcel, i20);
                            break;
                        case 6:
                            iT29 = iu7.T(parcel, i20);
                            break;
                        case 7:
                            fQ5 = iu7.Q(parcel, i20);
                            break;
                        case '\b':
                            jU9 = iu7.U(parcel, i20);
                            break;
                        case '\t':
                            zO8 = iu7.O(parcel, i20);
                            break;
                        case '\n':
                            jU8 = iu7.U(parcel, i20);
                            break;
                        case 11:
                            jU6 = iu7.U(parcel, i20);
                            break;
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                            iT27 = iu7.T(parcel, i20);
                            break;
                        case '\r':
                            iT28 = iu7.T(parcel, i20);
                            break;
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            zO9 = iu7.O(parcel, i20);
                            break;
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                            workSource = (WorkSource) iu7.m(parcel, i20, WorkSource.CREATOR);
                            break;
                        case LangUtils.HASH_SEED /* 17 */:
                            a3gVar2 = (a3g) iu7.m(parcel, i20, a3g.CREATOR);
                            break;
                    }
                }
                iu7.r(parcel, iE020);
                return new LocationRequest(iT30, jU11, jU10, jU9, jU7, jU8, iT29, fQ5, zO8, jU6, iT27, iT28, zO9, workSource, a3gVar2);
            case 21:
                int iE021 = iu7.e0(parcel);
                List listP = LocationResult.b;
                while (parcel.dataPosition() < iE021) {
                    int i21 = parcel.readInt();
                    if (((char) i21) != 1) {
                        iu7.Y(parcel, i21);
                    } else {
                        listP = iu7.p(parcel, i21, Location.CREATOR);
                    }
                }
                iu7.r(parcel, iE021);
                return new LocationResult(listP);
            case 22:
                int iE022 = iu7.e0(parcel);
                boolean zO10 = false;
                ArrayList arrayListP5 = null;
                boolean zO11 = false;
                while (parcel.dataPosition() < iE022) {
                    int i22 = parcel.readInt();
                    char c14 = (char) i22;
                    if (c14 == 1) {
                        arrayListP5 = iu7.p(parcel, i22, LocationRequest.CREATOR);
                    } else if (c14 == 2) {
                        zO10 = iu7.O(parcel, i22);
                    } else if (c14 != 3) {
                        iu7.Y(parcel, i22);
                    } else {
                        zO11 = iu7.O(parcel, i22);
                    }
                }
                iu7.r(parcel, iE022);
                return new pm7(arrayListP5, zO10, zO11);
            case 23:
                int iE023 = iu7.e0(parcel);
                Status status = null;
                rm7 rm7Var = null;
                while (parcel.dataPosition() < iE023) {
                    int i23 = parcel.readInt();
                    char c15 = (char) i23;
                    if (c15 == 1) {
                        status = (Status) iu7.m(parcel, i23, Status.CREATOR);
                    } else if (c15 != 2) {
                        iu7.Y(parcel, i23);
                    } else {
                        rm7Var = (rm7) iu7.m(parcel, i23, rm7.CREATOR);
                    }
                }
                iu7.r(parcel, iE023);
                return new qm7(status, rm7Var);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                int iE024 = iu7.e0(parcel);
                boolean zO12 = false;
                boolean zO13 = false;
                boolean zO14 = false;
                boolean zO15 = false;
                boolean zO16 = false;
                boolean zO17 = false;
                while (parcel.dataPosition() < iE024) {
                    int i24 = parcel.readInt();
                    switch ((char) i24) {
                        case 1:
                            zO12 = iu7.O(parcel, i24);
                            break;
                        case 2:
                            zO13 = iu7.O(parcel, i24);
                            break;
                        case 3:
                            zO14 = iu7.O(parcel, i24);
                            break;
                        case 4:
                            zO15 = iu7.O(parcel, i24);
                            break;
                        case 5:
                            zO16 = iu7.O(parcel, i24);
                            break;
                        case 6:
                            zO17 = iu7.O(parcel, i24);
                            break;
                        default:
                            iu7.Y(parcel, i24);
                            break;
                    }
                }
                iu7.r(parcel, iE024);
                return new rm7(zO12, zO13, zO14, zO15, zO16, zO17);
            case 25:
                int iE025 = iu7.e0(parcel);
                int iT31 = 0;
                boolean zO18 = false;
                boolean zO19 = false;
                int iT32 = 0;
                int iT33 = 0;
                while (parcel.dataPosition() < iE025) {
                    int i25 = parcel.readInt();
                    char c16 = (char) i25;
                    if (c16 == 1) {
                        iT31 = iu7.T(parcel, i25);
                    } else if (c16 == 2) {
                        zO18 = iu7.O(parcel, i25);
                    } else if (c16 == 3) {
                        zO19 = iu7.O(parcel, i25);
                    } else if (c16 == 4) {
                        iT32 = iu7.T(parcel, i25);
                    } else if (c16 != 5) {
                        iu7.Y(parcel, i25);
                    } else {
                        iT33 = iu7.T(parcel, i25);
                    }
                }
                iu7.r(parcel, iE025);
                return new ofc(iT31, zO18, zO19, iT32, iT33);
            case 26:
                int iE026 = iu7.e0(parcel);
                long jU12 = -1;
                long jU13 = -1;
                int iT34 = 1;
                int iT35 = 1;
                while (parcel.dataPosition() < iE026) {
                    int i26 = parcel.readInt();
                    char c17 = (char) i26;
                    if (c17 == 1) {
                        iT34 = iu7.T(parcel, i26);
                    } else if (c17 == 2) {
                        iT35 = iu7.T(parcel, i26);
                    } else if (c17 == 3) {
                        jU12 = iu7.U(parcel, i26);
                    } else if (c17 != 4) {
                        iu7.Y(parcel, i26);
                    } else {
                        jU13 = iu7.U(parcel, i26);
                    }
                }
                iu7.r(parcel, iE026);
                return new h1g(iT34, iT35, jU12, jU13);
            case 27:
                int iE027 = iu7.e0(parcel);
                int iT36 = 0;
                IBinder iBinderS2 = null;
                Float fR3 = null;
                while (parcel.dataPosition() < iE027) {
                    int i27 = parcel.readInt();
                    char c18 = (char) i27;
                    if (c18 == 2) {
                        iT36 = iu7.T(parcel, i27);
                    } else if (c18 == 3) {
                        iBinderS2 = iu7.S(parcel, i27);
                    } else if (c18 != 4) {
                        iu7.Y(parcel, i27);
                    } else {
                        fR3 = iu7.R(parcel, i27);
                    }
                }
                iu7.r(parcel, iE027);
                return new kw1(iT36, iBinderS2 != null ? new lhd(ks9.K0(iBinderS2)) : null, fR3);
            case 28:
                return new t0g((PendingIntent) parcel.readParcelable(bdc.class.getClassLoader()), parcel.readInt() != 0);
            default:
                int iE028 = iu7.e0(parcel);
                PendingIntent pendingIntent = null;
                int iT37 = 0;
                int iT38 = 0;
                String strN18 = null;
                while (parcel.dataPosition() < iE028) {
                    int i28 = parcel.readInt();
                    char c19 = (char) i28;
                    if (c19 == 1) {
                        iT37 = iu7.T(parcel, i28);
                    } else if (c19 == 2) {
                        iT38 = iu7.T(parcel, i28);
                    } else if (c19 == 3) {
                        pendingIntent = (PendingIntent) iu7.m(parcel, i28, PendingIntent.CREATOR);
                    } else if (c19 != 4) {
                        iu7.Y(parcel, i28);
                    } else {
                        strN18 = iu7.n(parcel, i28);
                    }
                }
                iu7.r(parcel, iE028);
                return new nd3(iT37, iT38, pendingIntent, strN18);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ydf[i];
            case 1:
                return new ya6[i];
            case 2:
                return new b03[i];
            case 3:
                return new ree[i];
            case 4:
                return new xyf[i];
            case 5:
                return new GoogleSignInAccount[i];
            case 6:
                return new GoogleSignInOptions[i];
            case 7:
                return new f0g[i];
            case 8:
                return new k0g[i];
            case 9:
                return new t39[i];
            case 10:
                return new p0g[i];
            case 11:
                return new q0g[i];
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new CameraPosition[i];
            case 13:
                return new h13[i];
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new Scope[i];
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new i97[i];
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new LocationAvailability[i];
            case LangUtils.HASH_SEED /* 17 */:
                return new GoogleMapOptions[i];
            case 18:
                return new s0e[i];
            case 19:
                return new v0e[i];
            case 20:
                return new LocationRequest[i];
            case 21:
                return new LocationResult[i];
            case 22:
                return new pm7[i];
            case 23:
                return new qm7[i];
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new rm7[i];
            case 25:
                return new ofc[i];
            case 26:
                return new h1g[i];
            case 27:
                return new kw1[i];
            case 28:
                return new bdc[i];
            default:
                return new nd3[i];
        }
    }
}
