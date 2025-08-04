package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.biometric.BiometricViewModel;
import androidx.fragment.app.a;
import androidx.fragment.app.b;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public final class mif implements tle {
    public Object X;
    public Object Y;
    public Object a;
    public Object b;
    public Object c;
    public Object o;

    public mif(im imVar, s16 s16Var, s16 s16Var2) {
        this.a = imVar;
        this.b = s16Var;
        this.c = s16Var2;
        this.o = mif.class.getName();
        final int i = 0;
        this.X = ez3.O(3, new s16(this) { // from class: kif
            public final /* synthetic */ mif b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new lif(this.b);
                    default:
                        mif mifVar = this.b;
                        lif lifVar = (lif) ((t97) mifVar.X).getValue();
                        zl0 zl0Var = new zl0();
                        b bVar = (b) mifVar.a;
                        if (bVar == null) {
                            throw new IllegalArgumentException("FragmentActivity must not be null.");
                        }
                        if (lifVar == null) {
                            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
                        }
                        vx5 vx5VarP = bVar.P();
                        BiometricViewModel biometricViewModel = (BiometricViewModel) new fzd(bVar).a(m7c.a(BiometricViewModel.class));
                        zl0Var.a = vx5VarP;
                        if (biometricViewModel != null) {
                            biometricViewModel.b = lifVar;
                        }
                        return zl0Var;
                }
            }
        });
        final int i2 = 1;
        this.Y = ez3.O(3, new s16(this) { // from class: kif
            public final /* synthetic */ mif b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new lif(this.b);
                    default:
                        mif mifVar = this.b;
                        lif lifVar = (lif) ((t97) mifVar.X).getValue();
                        zl0 zl0Var = new zl0();
                        b bVar = (b) mifVar.a;
                        if (bVar == null) {
                            throw new IllegalArgumentException("FragmentActivity must not be null.");
                        }
                        if (lifVar == null) {
                            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
                        }
                        vx5 vx5VarP = bVar.P();
                        BiometricViewModel biometricViewModel = (BiometricViewModel) new fzd(bVar).a(m7c.a(BiometricViewModel.class));
                        zl0Var.a = vx5VarP;
                        if (biometricViewModel != null) {
                            biometricViewModel.b = lifVar;
                        }
                        return zl0Var;
                }
            }
        });
    }

    public static z54 a(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0) {
                throw new IOException(wn6.h(i3, "Invalid value size: "));
            }
            int iMin = Math.min(i3, 10485760);
            byte[] bArrCopyOf = oze.f;
            int i4 = 0;
            while (i4 != i3) {
                int i5 = i4 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                dataInputStream.readFully(bArrCopyOf, i4, iMin);
                iMin = Math.min(i3 - i5, 10485760);
                i4 = i5;
            }
            map.put(utf, bArrCopyOf);
        }
        return new z54(map);
    }

    public static void b(z54 z54Var, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry> setEntrySet = z54Var.b.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public void c(stf stfVar, String str, String str2) {
        String string = ((b) this.a).getString(cic.r);
        if (!(true ^ (str2 == null || str2.length() == 0))) {
            str2 = null;
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Title must be set and non-empty.");
        }
        boolean zP = h2g.p(15);
        if (TextUtils.isEmpty(string) && !zP) {
            throw new IllegalArgumentException("Negative text must be set and non-empty.");
        }
        if (!TextUtils.isEmpty(string) && zP) {
            throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
        }
        ex exVar = new ex(str, str2, string);
        t97 t97Var = (t97) this.Y;
        if (stfVar == null) {
            ((zl0) t97Var.getValue()).a(exVar, null);
            return;
        }
        zl0 zl0Var = (zl0) t97Var.getValue();
        zl0Var.getClass();
        if ((15 & 255) == 255) {
            throw new IllegalArgumentException("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
        }
        if (Build.VERSION.SDK_INT < 30 && h2g.p(15)) {
            throw new IllegalArgumentException("Crypto-based authentication is not supported for device credential prior to API 30.");
        }
        zl0Var.a(exVar, stfVar);
    }

    public kpa d() {
        return new kpa((Uri) this.a, (Uri) this.b, (jw3) this.c, (js4) this.o, (Uri) this.X, (Uri) this.Y);
    }

    public n6g e(n6g n6gVar) {
        return n6gVar.j(new gr(2), new hy5(4, this));
    }

    public dw0 f(String str) {
        return (dw0) ((HashMap) this.a).get(str);
    }

    public MenuItem g(int i) {
        Toolbar toolbar = (Toolbar) this.b;
        if (toolbar != null) {
            return toolbar.getMenu().findItem(i);
        }
        return null;
    }

    public dw0 h(String str) {
        HashMap map = (HashMap) this.a;
        dw0 dw0Var = (dw0) map.get(str);
        if (dw0Var != null) {
            return dw0Var;
        }
        SparseArray sparseArray = (SparseArray) this.b;
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            iKeyAt = i;
        }
        dw0 dw0Var2 = new dw0(iKeyAt, str, z54.c);
        map.put(str, dw0Var2);
        sparseArray.put(iKeyAt, str);
        ((SparseBooleanArray) this.o).put(iKeyAt, true);
        ((fw0) this.X).d(dw0Var2);
        return dw0Var2;
    }

    public void i(long j) {
        fw0 fw0Var;
        fw0 fw0Var2 = (fw0) this.X;
        fw0Var2.i(j);
        fw0 fw0Var3 = (fw0) this.Y;
        if (fw0Var3 != null) {
            fw0Var3.i(j);
        }
        boolean zF = fw0Var2.f();
        SparseArray sparseArray = (SparseArray) this.b;
        HashMap map = (HashMap) this.a;
        if (zF || (fw0Var = (fw0) this.Y) == null || !fw0Var.f()) {
            fw0Var2.j(map, sparseArray);
        } else {
            ((fw0) this.Y).j(map, sparseArray);
            fw0Var2.a(map);
        }
        fw0 fw0Var4 = (fw0) this.Y;
        if (fw0Var4 != null) {
            fw0Var4.k();
            this.Y = null;
        }
    }

    public void j(String str) {
        HashMap map = (HashMap) this.a;
        dw0 dw0Var = (dw0) map.get(str);
        if (dw0Var != null && dw0Var.c.isEmpty() && dw0Var.d.isEmpty()) {
            map.remove(str);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.o;
            int i = dw0Var.a;
            boolean z = sparseBooleanArray.get(i);
            ((fw0) this.X).b(dw0Var, z);
            SparseArray sparseArray = (SparseArray) this.b;
            if (z) {
                sparseArray.remove(i);
                sparseBooleanArray.delete(i);
            } else {
                sparseArray.put(i, null);
                ((SparseBooleanArray) this.c).put(i, true);
            }
        }
    }

    public void k(String str, String str2, Bundle bundle) {
        int i;
        String str3;
        String strEncodeToString;
        boolean zG;
        int i2;
        PackageInfo packageInfo;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        ih5 ih5Var = (ih5) this.a;
        ih5Var.a();
        bundle.putString("gmp_app_id", ih5Var.c.b);
        z29 z29Var = (z29) this.b;
        synchronized (z29Var) {
            try {
                if (z29Var.a == 0) {
                    try {
                        packageInfo = ((Context) z29Var.d).getPackageManager().getPackageInfo("com.google.android.gms", 0);
                    } catch (PackageManager.NameNotFoundException e) {
                        e.toString();
                        packageInfo = null;
                    }
                    if (packageInfo != null) {
                        z29Var.a = packageInfo.versionCode;
                    }
                }
                i = z29Var.a;
            } finally {
            }
        }
        bundle.putString("gmsv", Integer.toString(i));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((z29) this.b).g());
        z29 z29Var2 = (z29) this.b;
        synchronized (z29Var2) {
            try {
                if (((String) z29Var2.e) == null) {
                    z29Var2.j();
                }
                str3 = (String) z29Var2.e;
            } finally {
            }
        }
        bundle.putString("app_ver_name", str3);
        ih5 ih5Var2 = (ih5) this.a;
        ih5Var2.a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(ih5Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        try {
            String str4 = ((t90) gwf.a(((lh5) ((mh5) this.Y)).d())).a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException | ExecutionException unused2) {
        }
        bundle.putString("appid", (String) gwf.a(((lh5) ((mh5) this.Y)).c()));
        bundle.putString("cliv", "fcm-24.0.1");
        if6 if6Var = (if6) ((jib) this.X).get();
        dc4 dc4Var = (dc4) ((jib) this.o).get();
        if (if6Var == null || dc4Var == null) {
            return;
        }
        z74 z74Var = (z74) if6Var;
        synchronized (z74Var) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jf6 jf6Var = (jf6) z74Var.a.get();
            synchronized (jf6Var) {
                zG = jf6Var.g(jCurrentTimeMillis);
            }
            if (zG) {
                synchronized (jf6Var) {
                    String strD = jf6Var.d(System.currentTimeMillis());
                    jf6Var.a.edit().putString("last-used-date", strD).commit();
                    jf6Var.f(strD);
                }
                i2 = 3;
            } else {
                i2 = 1;
            }
        }
        if (i2 != 1) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(hr1.t(i2)));
            bundle.putString("Firebase-Client", dc4Var.a());
        }
    }

    public void l(String str) {
        TextView textView = (TextView) this.o;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void m() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        b bVarM = ((mn) this.a).M();
        Toolbar toolbar = (Toolbar) this.b;
        if (toolbar == null || bVarM == null) {
            return;
        }
        dn dnVar = (dn) ((im) bVarM).V();
        if (dnVar.y0 instanceof Activity) {
            dnVar.z();
            n1g n1gVar = dnVar.D0;
            if (n1gVar instanceof trf) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            dnVar.E0 = null;
            if (n1gVar != null) {
                n1gVar.I();
            }
            dnVar.D0 = null;
            Object obj = dnVar.y0;
            wle wleVar = new wle(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : dnVar.F0, dnVar.B0);
            dnVar.D0 = wleVar;
            dnVar.B0.b = wleVar.h;
            toolbar.setBackInvokedCallbackEnabled(true);
            dnVar.a();
        }
    }

    public n6g n(String str, String str2, Bundle bundle) {
        int i;
        try {
            k(str, str2, bundle);
            zgc zgcVar = (zgc) this.c;
            hw9 hw9Var = zgcVar.c;
            int iG = hw9Var.g();
            mh4 mh4Var = mh4.o;
            if (iG < 12000000) {
                return hw9Var.h() != 0 ? zgcVar.a(bundle).k(mh4Var, new d4b(zgcVar, 18, bundle)) : gwf.n(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            i6g i6gVarG = i6g.g(zgcVar.b);
            synchronized (i6gVarG) {
                i = i6gVarG.b;
                i6gVarG.b = i + 1;
            }
            return i6gVarG.h(new v5g(i, 1, bundle, 1)).j(mh4Var, bqc.A0);
        } catch (InterruptedException | ExecutionException e) {
            return gwf.n(e);
        }
    }

    public void o() {
        ((fw0) this.X).h((HashMap) this.a);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.c;
        int size = sparseBooleanArray.size();
        for (int i = 0; i < size; i++) {
            ((SparseArray) this.b).remove(sparseBooleanArray.keyAt(i));
        }
        sparseBooleanArray.clear();
        ((SparseBooleanArray) this.o).clear();
    }

    @Override // defpackage.tle
    public boolean onMenuItemClick(MenuItem menuItem) {
        return true;
    }

    public mif(ci9 ci9Var) {
        wce wceVar = (wce) ci9Var.c;
        mn mnVar = (mn) ci9Var.d;
        if (((WeakReference) mnVar.c).get() != null) {
        } else {
            WeakReference weakReference = (WeakReference) mnVar.b;
            if (weakReference.get() != null) {
                ((a) weakReference.get()).e0();
            } else {
                throw new IllegalStateException("ContextWeakWrapper should have Activity or Fragment");
            }
        }
        zg4.b();
        this.a = mnVar;
        Toolbar toolbar = (Toolbar) ci9Var.e;
        this.b = toolbar;
        this.c = wceVar;
        if (toolbar != null) {
            toolbar.setVisibility(0);
        }
        toolbar.findViewById(yqb.toolbar);
        this.Y = toolbar.findViewById(yqb.toolbar__wrapper_title);
        TextView textView = (TextView) toolbar.findViewById(ci9Var.b);
        this.o = textView;
        if (textView != null) {
            new yge(textView, e07.a(textView.getContext())).a();
        }
        this.X = (TextView) toolbar.findViewById(yqb.toolbar_subtitle);
        if (((TextView) this.o) != null) {
            toolbar.setContentInsetStartWithNavigation(0);
            TextView textView2 = (TextView) this.o;
            textView2.getContext();
            at7.g(textView2, zg4.a(8.0f));
            TextView textView3 = (TextView) this.X;
            if (textView3 != null) {
                ((TextView) this.o).getContext();
                at7.g(textView3, zg4.a(8.0f));
            }
        }
        wce wceVar2 = (wce) this.c;
        js.d(wceVar2, toolbar, (TextView) this.o, (TextView) this.X, wceVar2.F, wceVar2.M);
        toolbar.m(bsb.menu_empty);
        toolbar.setOnMenuItemClickListener(this);
        at7.i(toolbar, new f5(19, this));
    }
}
