package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CancellationException;
import org.apache.http.util.LangUtils;
import ru.ok.android.externcalls.sdk.api.GetAnonymTokenByLinkRequest;
import ru.ok.android.externcalls.sdk.api.InternalIdResponse;
import ru.ok.android.externcalls.sdk.api.JoinByLinkResponse;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class yc5 implements of3, v1b, j26, dh5, i83, j75, k75, kt0, h67, e26, so6, to6, x1b {
    public final /* synthetic */ int a;

    public /* synthetic */ yc5(int i) {
        this.a = i;
    }

    @Override // defpackage.j75
    public d75[] a() {
        switch (this.a) {
            case 13:
                return new d75[]{new oi5()};
            default:
                return new d75[]{new to5()};
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 0:
                udd.s("ad5", "onEvent: UpdateMessageEvent: message deleted", (Throwable) obj);
                break;
            case 1:
                udd.s("ad5", "failed to open file attach", (Throwable) obj);
                break;
            case 2:
                udd.s("ad5", "onEvent DownloadCompleteEvent: failed", (Throwable) obj);
                break;
            case 5:
                udd.s("ad5", "initFileSharingProgressDialog: error", (Throwable) obj);
                break;
            case 18:
                udd.s("FrgAttachView", "fail", (Throwable) obj);
                break;
            case 19:
                udd.s("ru.ok.messages.views.fragments.FrgProfilePhoto", "fail", (Throwable) obj);
                break;
            default:
                m00 m00Var = (m00) obj;
                m00Var.i = g10.o;
                m00Var.k = 0.0f;
                m00Var.p = 0L;
                m00Var.o = 0L;
                break;
        }
    }

    @Override // defpackage.x1b
    /* renamed from: apply */
    public boolean mo2apply(Object obj) {
        CancellationException cancellationException = fr6.l;
        return true;
    }

    @Override // defpackage.so6, defpackage.to6
    public boolean c(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
        }
        return false;
    }

    @Override // defpackage.kt0
    public lt0 e(Bundle bundle) {
        switch (this.a) {
            case LangUtils.HASH_SEED /* 17 */:
                tu5 tu5Var = new tu5();
                if (bundle != null) {
                    ClassLoader classLoader = mt0.class.getClassLoader();
                    int i = mze.a;
                    bundle.setClassLoader(classLoader);
                }
                String string = bundle.getString(Integer.toString(0, 36));
                vu5 vu5Var = vu5.V0;
                String str = vu5Var.a;
                if (string == null) {
                    string = str;
                }
                tu5Var.a = string;
                String string2 = bundle.getString(Integer.toString(1, 36));
                if (string2 == null) {
                    string2 = vu5Var.b;
                }
                tu5Var.b = string2;
                String string3 = bundle.getString(Integer.toString(2, 36));
                if (string3 == null) {
                    string3 = vu5Var.c;
                }
                tu5Var.c = string3;
                tu5Var.d = bundle.getInt(Integer.toString(3, 36), vu5Var.o);
                tu5Var.e = bundle.getInt(Integer.toString(4, 36), vu5Var.X);
                tu5Var.f = bundle.getInt(Integer.toString(5, 36), vu5Var.Y);
                tu5Var.g = bundle.getInt(Integer.toString(6, 36), vu5Var.Z);
                String string4 = bundle.getString(Integer.toString(7, 36));
                if (string4 == null) {
                    string4 = vu5Var.x0;
                }
                tu5Var.h = string4;
                y29 y29Var = (y29) bundle.getParcelable(Integer.toString(8, 36));
                if (y29Var == null) {
                    y29Var = vu5Var.y0;
                }
                tu5Var.i = y29Var;
                String string5 = bundle.getString(Integer.toString(9, 36));
                if (string5 == null) {
                    string5 = vu5Var.z0;
                }
                tu5Var.j = string5;
                String string6 = bundle.getString(Integer.toString(10, 36));
                if (string6 == null) {
                    string6 = vu5Var.A0;
                }
                tu5Var.k = string6;
                tu5Var.l = bundle.getInt(Integer.toString(11, 36), vu5Var.B0);
                ArrayList arrayList = new ArrayList();
                int i2 = 0;
                while (true) {
                    String string7 = Integer.toString(12, 36);
                    String string8 = Integer.toString(i2, 36);
                    StringBuilder sb = new StringBuilder(me4.e(me4.e(1, string7), string8));
                    sb.append(string7);
                    sb.append("_");
                    sb.append(string8);
                    byte[] byteArray = bundle.getByteArray(sb.toString());
                    if (byteArray == null) {
                        tu5Var.m = arrayList;
                        tu5Var.n = (wn4) bundle.getParcelable(Integer.toString(13, 36));
                        tu5Var.o = bundle.getLong(Integer.toString(14, 36), vu5Var.E0);
                        tu5Var.p = bundle.getInt(Integer.toString(15, 36), vu5Var.F0);
                        tu5Var.q = bundle.getInt(Integer.toString(16, 36), vu5Var.G0);
                        tu5Var.r = bundle.getFloat(Integer.toString(17, 36), vu5Var.H0);
                        tu5Var.s = bundle.getInt(Integer.toString(18, 36), vu5Var.I0);
                        tu5Var.t = bundle.getFloat(Integer.toString(19, 36), vu5Var.J0);
                        tu5Var.u = bundle.getByteArray(Integer.toString(20, 36));
                        tu5Var.v = bundle.getInt(Integer.toString(21, 36), vu5Var.L0);
                        Bundle bundle2 = bundle.getBundle(Integer.toString(22, 36));
                        tu5Var.w = bundle2 == null ? null : new y23(bundle2.getInt(Integer.toString(0, 36), -1), bundle2.getInt(Integer.toString(1, 36), -1), bundle2.getInt(Integer.toString(2, 36), -1), bundle2.getByteArray(Integer.toString(3, 36)));
                        tu5Var.x = bundle.getInt(Integer.toString(23, 36), vu5Var.N0);
                        tu5Var.y = bundle.getInt(Integer.toString(24, 36), vu5Var.O0);
                        tu5Var.z = bundle.getInt(Integer.toString(25, 36), vu5Var.P0);
                        tu5Var.A = bundle.getInt(Integer.toString(26, 36), vu5Var.Q0);
                        tu5Var.B = bundle.getInt(Integer.toString(27, 36), vu5Var.R0);
                        tu5Var.C = bundle.getInt(Integer.toString(28, 36), vu5Var.S0);
                        tu5Var.D = bundle.getInt(Integer.toString(29, 36), vu5Var.T0);
                        return new vu5(tu5Var);
                    }
                    arrayList.add(byteArray);
                    i2++;
                }
            default:
                swb.e(bundle.getInt(Integer.toString(0, 36), -1) == 0);
                return bundle.getBoolean(Integer.toString(1, 36), false) ? new kf6(bundle.getBoolean(Integer.toString(2, 36), false)) : new kf6();
        }
    }

    @Override // defpackage.dh5
    public void f(long j) {
    }

    public String g(Context context) {
        switch (this.a) {
            case 8:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
            case 9:
                ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                return applicationInfo2 != null ? String.valueOf(applicationInfo2.minSdkVersion) : "";
            case 10:
                return context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? "tv" : context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "watch" : context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? "auto" : context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") ? "embedded" : "";
            default:
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                return installerPackageName != null ? FirebaseCommonRegistrar.a(installerPackageName) : "";
        }
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        return FirebaseInstallationsRegistrar.lambda$getComponents$0(uwbVar);
    }

    @Override // defpackage.h67
    public Object parse(m67 m67Var) {
        switch (this.a) {
            case 20:
                return GetAnonymTokenByLinkRequest.lambda$static$0(m67Var);
            case 26:
                return InternalIdResponse.parse(m67Var);
            case 28:
                return JoinByLinkResponse.lambda$static$0(m67Var);
            default:
                return m67Var.H();
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        return ((xm8) obj).a.l(j10.y0);
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 4:
                return ((xm8) obj).a.D0.x(j10.y0);
            case 5:
            default:
                pj6 pj6Var = (pj6) obj;
                pj6Var.d();
                return ws6.j(jjd.S(new kce(19), pj6Var.X0.b));
            case 6:
                return new xb5(null, Collections.singletonList(new vb5(3, 0, 0, 0, ((pd5) obj).c)));
        }
    }

    @Override // defpackage.k75
    /* renamed from: a */
    public e75[] mo0a() {
        switch (this.a) {
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new e75[]{new pi5()};
            default:
                return new e75[]{new uo5()};
        }
    }
}
