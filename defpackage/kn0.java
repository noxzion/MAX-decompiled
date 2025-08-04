package defpackage;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class kn0 implements lnc {
    public final Bitmap a;
    public int b;
    public final int c;
    public final int d;
    public final Serializable e;
    public final Object f;

    public kn0(String str, Bitmap bitmap) {
        this.a = bitmap;
        this.e = str;
        this.b = bitmap.getByteCount();
        this.c = bitmap.getWidth();
        this.d = bitmap.getHeight();
        this.f = MediaStore.Images.Media.getContentUri("external_primary");
    }

    @Override // defpackage.lnc
    public int a() {
        return 2;
    }

    @Override // defpackage.lnc
    public void b(ContentResolver contentResolver, Uri uri) throws FileNotFoundException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri, "w");
        if (outputStreamOpenOutputStream != null) {
            try {
                this.a.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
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
        return (Uri) this.f;
    }

    @Override // defpackage.lnc
    public String d() {
        return (String) this.e;
    }

    @Override // defpackage.lnc
    public Integer e() {
        return Integer.valueOf(this.b);
    }

    @Override // defpackage.lnc
    public void f(File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file.getAbsoluteFile());
        try {
            this.a.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            urd.l(fileOutputStream, null);
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.b0d g() {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kn0.g():b0d");
    }

    @Override // defpackage.lnc
    public Integer getHeight() {
        return Integer.valueOf(this.d);
    }

    @Override // defpackage.lnc
    public Integer getWidth() {
        return Integer.valueOf(this.c);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kn0(Bitmap bitmap, int i) {
        this(Environment.DIRECTORY_PICTURES, bitmap);
        switch (i) {
            case 1:
                ArrayList arrayList = new ArrayList();
                this.e = arrayList;
                this.b = 16;
                this.c = 12544;
                this.d = -1;
                ArrayList arrayList2 = new ArrayList();
                this.f = arrayList2;
                if (!bitmap.isRecycled()) {
                    arrayList2.add(b0d.Z);
                    this.a = bitmap;
                    arrayList.add(fde.d);
                    arrayList.add(fde.e);
                    arrayList.add(fde.f);
                    arrayList.add(fde.g);
                    arrayList.add(fde.h);
                    arrayList.add(fde.i);
                    return;
                }
                throw new IllegalArgumentException("Bitmap is not valid");
            default:
                return;
        }
    }
}
