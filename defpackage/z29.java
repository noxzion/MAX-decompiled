package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* loaded from: classes.dex */
public final class z29 implements lnc {
    public int a;
    public String b;
    public int c;
    public final Object d;
    public Comparable e;

    public z29(jl8 jl8Var, int i, String str) {
        this.d = jl8Var;
        this.a = i;
        this.b = str;
        this.c = jl8Var.U();
        this.e = MediaStore.Images.Media.getContentUri("external_primary");
    }

    public static String h(ih5 ih5Var) {
        ih5Var.a();
        rh5 rh5Var = ih5Var.c;
        String str = rh5Var.e;
        if (str != null) {
            return str;
        }
        ih5Var.a();
        String str2 = rh5Var.b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    @Override // defpackage.lnc
    public int a() {
        return this.a;
    }

    @Override // defpackage.lnc
    public void b(ContentResolver contentResolver, Uri uri) throws FileNotFoundException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri, "w");
        if (outputStreamOpenOutputStream != null) {
            try {
                k(outputStreamOpenOutputStream);
                urd.l(outputStreamOpenOutputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    urd.l(outputStreamOpenOutputStream, th);
                    throw th2;
                }
            }
        }
    }

    @Override // defpackage.lnc
    public Uri c() {
        return (Uri) this.e;
    }

    @Override // defpackage.lnc
    public String d() {
        return this.b;
    }

    @Override // defpackage.lnc
    public Integer e() {
        return Integer.valueOf(this.c);
    }

    @Override // defpackage.lnc
    public void f(File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            k(fileOutputStream);
            urd.l(fileOutputStream, null);
        } finally {
        }
    }

    public synchronized String g() {
        try {
            if (this.b == null) {
                j();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    @Override // defpackage.lnc
    public Integer getHeight() {
        return null;
    }

    @Override // defpackage.lnc
    public Integer getWidth() {
        return null;
    }

    public boolean i() {
        int i;
        synchronized (this) {
            i = this.c;
            if (i == 0) {
                PackageManager packageManager = ((Context) this.d).getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    i = 0;
                } else {
                    Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent.setPackage("com.google.android.gms");
                    List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
                        this.c = 2;
                    } else {
                        this.c = 2;
                    }
                    i = 2;
                }
            }
        }
        return i != 0;
    }

    public synchronized void j() {
        PackageInfo packageInfo;
        try {
            packageInfo = ((Context) this.d).getPackageManager().getPackageInfo(((Context) this.d).getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.toString();
            packageInfo = null;
        }
        if (packageInfo != null) {
            this.b = Integer.toString(packageInfo.versionCode);
            this.e = packageInfo.versionName;
        }
    }

    public void k(OutputStream outputStream) throws IOException {
        int i;
        byte[] bArr = new byte[2048];
        int i2 = 0;
        do {
            i = this.c;
            int iMin = Math.min(2048, i - i2);
            ((jl8) this.d).S(i2, 0, iMin, bArr);
            outputStream.write(bArr, 0, iMin);
            i2 += iMin;
        } while (i2 < i);
        outputStream.flush();
    }

    public z29(Context context) {
        this.c = 0;
        this.d = context;
    }
}
