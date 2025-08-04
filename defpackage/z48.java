package defpackage;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z48 extends Binder implements hn6 {
    public final WeakReference c;

    public z48(o48 o48Var) {
        attachInterface(this, "androidx.media3.session.IMediaController");
        this.c = new WeakReference(o48Var);
    }

    public static hn6 k(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof hn6)) {
            return (hn6) iInterfaceQueryLocalInterface;
        }
        gn6 gn6Var = new gn6();
        gn6Var.c = iBinder;
        return gn6Var;
    }

    @Override // defpackage.hn6
    public final void A(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            R(new v48(eya.c(bundle)));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for Commands", e);
        }
    }

    @Override // defpackage.hn6
    public final void D(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            R(new hy5(20, n2d.b(bundle)));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for SessionPositionInfo", e);
        }
    }

    @Override // defpackage.hn6
    public final void F0(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            G0(i, p2d.a(bundle));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for SessionResult", e);
        }
    }

    public final void G0(int i, Object obj) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            o48 o48Var = (o48) this.c.get();
            if (o48Var == null) {
                return;
            }
            o48Var.b.s(i, obj);
            o48Var.a.G(new n30(i, 11, o48Var));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // defpackage.hn6
    public final void H(int i, Bundle bundle, Bundle bundle2) {
        m3d m3dVar;
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            o48 o48Var = (o48) this.c.get();
            int iF = (o48Var == null || (m3dVar = o48Var.k) == null) ? -1 : m3dVar.a.f();
            if (iF == -1) {
                return;
            }
            try {
                R(new e44(fza.r(iF, bundle), 29, new dza(bundle2.getBoolean(dza.d, false), bundle2.getBoolean(dza.e, false))));
            } catch (RuntimeException e) {
                ez3.k0("Ignoring malformed Bundle for BundlingExclusions", e);
            }
        } catch (RuntimeException e2) {
            ez3.k0("Ignoring malformed Bundle for PlayerInfo", e2);
        }
    }

    @Override // defpackage.hn6
    public final void M(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            G0(i, gb7.a(bundle));
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for LibraryResult", e);
        }
    }

    public final void R(y48 y48Var) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            o48 o48Var = (o48) this.c.get();
            if (o48Var == null) {
                return;
            }
            oze.W(o48Var.a.X, new zo5(o48Var, 17, y48Var));
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // defpackage.hn6
    public final void b(int i) {
        R(new j67(26));
    }

    @Override // defpackage.hn6
    public final void c(int i) {
        R(new j67(27));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        int i3;
        String str;
        m3d m3dVar;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaController");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaController");
            return true;
        }
        if (i == 4001) {
            parcel.readInt();
            String string = parcel.readString();
            i3 = parcel.readInt();
            Bundle bundle = (Bundle) a24.b(parcel, Bundle.CREATOR);
            if (TextUtils.isEmpty(string)) {
                ez3.j0("onChildrenChanged(): Ignoring empty parentId");
            } else if (i3 < 0) {
                str = "onChildrenChanged(): Ignoring negative itemCount: ";
                us8.l(i3, str);
            } else if (bundle == null) {
                R(new j67(28));
            } else {
                try {
                    h78.a(bundle);
                    R(new j67(28));
                } catch (RuntimeException e) {
                    ez3.k0("Ignoring malformed Bundle for LibraryParams", e);
                }
            }
        } else if (i != 4002) {
            switch (i) {
                case 3001:
                    r(parcel.readInt(), (Bundle) a24.b(parcel, Bundle.CREATOR));
                    break;
                case 3002:
                    F0(parcel.readInt(), (Bundle) a24.b(parcel, Bundle.CREATOR));
                    break;
                case 3003:
                    M(parcel.readInt(), (Bundle) a24.b(parcel, Bundle.CREATOR));
                    break;
                case 3004:
                    int i4 = parcel.readInt();
                    ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                    if (arrayListCreateTypedArrayList != null) {
                        try {
                            o48 o48Var = (o48) this.c.get();
                            int iF = (o48Var == null || (m3dVar = o48Var.k) == null) ? -1 : m3dVar.a.f();
                            if (iF == -1) {
                                break;
                            } else {
                                ts6 ts6VarI = ws6.i();
                                for (int i5 = 0; i5 < arrayListCreateTypedArrayList.size(); i5++) {
                                    Bundle bundle2 = (Bundle) arrayListCreateTypedArrayList.get(i5);
                                    bundle2.getClass();
                                    ts6VarI.a(t33.b(iF, bundle2));
                                }
                                R(new hc0(i4, ts6VarI.j()));
                                break;
                            }
                        } catch (RuntimeException e2) {
                            ez3.k0("Ignoring malformed Bundle for CommandButton", e2);
                            break;
                        }
                    }
                    break;
                case 3005:
                    int i6 = parcel.readInt();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    Bundle bundle3 = (Bundle) a24.b(parcel, creator);
                    Bundle bundle4 = (Bundle) a24.b(parcel, creator);
                    if (bundle3 != null && bundle4 != null) {
                        try {
                            R(new x34(i6, v1d.a(bundle3), bundle4));
                            break;
                        } catch (RuntimeException e3) {
                            ez3.k0("Ignoring malformed Bundle for SessionCommand", e3);
                            break;
                        }
                    } else {
                        ez3.j0("Ignoring custom command with null args.");
                        break;
                    }
                case 3006:
                    c(parcel.readInt());
                    break;
                case 3007:
                    q0(parcel.readInt(), (Bundle) a24.b(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    break;
                case 3008:
                    D(parcel.readInt(), (Bundle) a24.b(parcel, Bundle.CREATOR));
                    break;
                case 3009:
                    A(parcel.readInt(), (Bundle) a24.b(parcel, Bundle.CREATOR));
                    break;
                case 3010:
                    parcel.readInt();
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    Bundle bundle5 = (Bundle) a24.b(parcel, creator2);
                    Bundle bundle6 = (Bundle) a24.b(parcel, creator2);
                    if (bundle5 != null && bundle6 != null) {
                        try {
                            try {
                                R(new w48(w1d.b(bundle5), 0, eya.c(bundle6)));
                                break;
                            } catch (RuntimeException e4) {
                                ez3.k0("Ignoring malformed Bundle for Commands", e4);
                                break;
                            }
                        } catch (RuntimeException e5) {
                            ez3.k0("Ignoring malformed Bundle for SessionCommands", e5);
                            break;
                        }
                    }
                    break;
                case 3011:
                    b(parcel.readInt());
                    break;
                case 3012:
                    parcel.readInt();
                    if (((Bundle) a24.b(parcel, Bundle.CREATOR)) == null) {
                        ez3.j0("Ignoring null Bundle for extras");
                        break;
                    } else {
                        R(new x48(0));
                        break;
                    }
                case 3013:
                    int i7 = parcel.readInt();
                    Parcelable.Creator creator3 = Bundle.CREATOR;
                    H(i7, (Bundle) a24.b(parcel, creator3), (Bundle) a24.b(parcel, creator3));
                    break;
                case 3014:
                    parcel.readInt();
                    if (((PendingIntent) a24.b(parcel, PendingIntent.CREATOR)) == null) {
                        ez3.j0("Ignoring null session activity intent");
                        break;
                    } else {
                        R(new j67(29));
                        break;
                    }
                case 3015:
                    parcel.readInt();
                    try {
                        f2d.a((Bundle) a24.b(parcel, Bundle.CREATOR));
                        R(new j67(24));
                        break;
                    } catch (RuntimeException e6) {
                        ez3.k0("Ignoring malformed Bundle for SessionError", e6);
                        break;
                    }
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        } else {
            parcel.readInt();
            String string2 = parcel.readString();
            i3 = parcel.readInt();
            Bundle bundle7 = (Bundle) a24.b(parcel, Bundle.CREATOR);
            if (TextUtils.isEmpty(string2)) {
                ez3.j0("onSearchResultChanged(): Ignoring empty query");
            } else if (i3 < 0) {
                str = "onSearchResultChanged(): Ignoring negative itemCount: ";
                us8.l(i3, str);
            } else if (bundle7 == null) {
                R(new j67(25));
            } else {
                try {
                    h78.a(bundle7);
                    R(new j67(25));
                } catch (RuntimeException e7) {
                    ez3.k0("Ignoring malformed Bundle for LibraryParams", e7);
                }
            }
        }
        return true;
    }

    @Override // defpackage.hn6
    public final void q0(int i, Bundle bundle, boolean z) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(dza.d, z);
        bundle2.putBoolean(dza.e, true);
        H(i, bundle, bundle2);
    }

    @Override // defpackage.hn6
    public final void r(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            R(new hy5(19, sd3.a(bundle)));
        } catch (RuntimeException e) {
            ez3.k0("Malformed Bundle for ConnectionResult. Disconnected from the session.", e);
            c(i);
        }
    }
}
