package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import com.google.android.material.chip.ChipGroup;
import io.reactivex.rxjava3.exceptions.CompositeException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class lga implements nxa, bw9 {
    public static final byte[] Y = {-1, -39};
    public Object X;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object o;

    public lga() {
        this.c = new HashMap();
        this.o = new HashSet();
    }

    public static BitmapFactory.Options k(ax4 ax4Var, Bitmap.Config config, boolean z) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = ax4Var.w0;
        options.inJustDecodeBounds = true;
        options.inDither = true;
        boolean z2 = config == Bitmap.Config.HARDWARE;
        if (!z2) {
            options.inPreferredConfig = config;
        }
        options.inMutable = true;
        if (!z) {
            BitmapFactory.decodeStream(ax4Var.n(), null, options);
            if (options.outWidth == -1 || options.outHeight == -1) {
                throw new IllegalArgumentException();
            }
        }
        if (z2) {
            options.inPreferredConfig = config;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    @Override // defpackage.nxa
    public e13 a(ax4 ax4Var, Bitmap.Config config) {
        BitmapFactory.Options optionsK = k(ax4Var, config, this.a);
        boolean z = optionsK.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            InputStream inputStreamN = ax4Var.n();
            inputStreamN.getClass();
            return h(inputStreamN, optionsK, null);
        } catch (RuntimeException e) {
            if (z) {
                return this.a(ax4Var, Bitmap.Config.ARGB_8888);
            }
            throw e;
        }
    }

    @Override // defpackage.bw9
    public void b() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a = true;
        ((bw9) this.c).b();
    }

    @Override // defpackage.bw9
    public void c(Object obj) {
        if (this.b) {
            return;
        }
        ((bw9) this.c).c(obj);
    }

    @Override // defpackage.bw9
    public void d(xi4 xi4Var) {
        bw1 bw1Var = (bw1) this.X;
        bw1Var.getClass();
        bj4.c(bw1Var, xi4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    @Override // defpackage.nxa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.e13 e(defpackage.ax4 r6, android.graphics.Bitmap.Config r7, int r8, android.graphics.ColorSpace r9) throws java.io.IOException {
        /*
            r5 = this;
            lq6 r0 = r6.c
            lq6 r1 = defpackage.o84.a
            r2 = 1
            r3 = 0
            if (r0 == r1) goto Le
            lq6 r1 = defpackage.o84.l
            if (r0 == r1) goto Le
        Lc:
            r0 = r2
            goto L37
        Le:
            o3e r0 = r6.b
            if (r0 == 0) goto L13
            goto Lc
        L13:
            e13 r0 = r6.a
            r0.getClass()
            java.lang.Object r0 = r0.e0()
            jl8 r0 = (defpackage.jl8) r0
            r1 = 2
            if (r8 >= r1) goto L23
        L21:
            r0 = r3
            goto L37
        L23:
            int r1 = r8 + (-2)
            byte r1 = r0.o(r1)
            r4 = -1
            if (r1 != r4) goto L21
            int r1 = r8 + (-1)
            byte r0 = r0.o(r1)
            r1 = -39
            if (r0 != r1) goto L21
            goto Lc
        L37:
            boolean r1 = r5.a
            android.graphics.BitmapFactory$Options r7 = k(r6, r7, r1)
            java.io.InputStream r1 = r6.n()
            r1.getClass()
            int r4 = r6.o()
            if (r4 <= r8) goto L50
            uc7 r4 = new uc7
            r4.<init>(r1, r8)
            r1 = r4
        L50:
            if (r0 != 0) goto L5a
            x9e r0 = new x9e
            byte[] r4 = defpackage.lga.Y
            r0.<init>(r1, r4)
            r1 = r0
        L5a:
            android.graphics.Bitmap$Config r0 = r7.inPreferredConfig
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            if (r0 == r4) goto L61
            goto L62
        L61:
            r2 = r3
        L62:
            t54 r5 = r5.h(r1, r7, r9)     // Catch: java.lang.Throwable -> L6f java.lang.RuntimeException -> L71
            r1.close()     // Catch: java.io.IOException -> L6a
            goto L6e
        L6a:
            r6 = move-exception
            r6.printStackTrace()
        L6e:
            return r5
        L6f:
            r5 = move-exception
            goto L84
        L71:
            r7 = move-exception
            if (r2 == 0) goto L83
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> L6f
            e13 r5 = r5.e(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6f
            r1.close()     // Catch: java.io.IOException -> L7e
            goto L82
        L7e:
            r6 = move-exception
            r6.printStackTrace()
        L82:
            return r5
        L83:
            throw r7     // Catch: java.lang.Throwable -> L6f
        L84:
            r1.close()     // Catch: java.io.IOException -> L88
            goto L8c
        L88:
            r6 = move-exception
            r6.printStackTrace()
        L8c:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lga.e(ax4, android.graphics.Bitmap$Config, int, android.graphics.ColorSpace):e13");
    }

    public boolean f(iw7 iw7Var) {
        int id = iw7Var.getId();
        HashSet hashSet = (HashSet) this.o;
        if (hashSet.contains(Integer.valueOf(id))) {
            return false;
        }
        iw7 iw7Var2 = (iw7) ((HashMap) this.c).get(Integer.valueOf(l()));
        if (iw7Var2 != null) {
            n(iw7Var2, false);
        }
        boolean zAdd = hashSet.add(Integer.valueOf(id));
        if (!iw7Var.isChecked()) {
            iw7Var.setChecked(true);
        }
        return zAdd;
    }

    public void g() {
        boolean z = !((HashSet) this.o).isEmpty();
        Iterator it = ((HashMap) this.c).values().iterator();
        while (it.hasNext()) {
            n((iw7) it.next(), false);
        }
        if (z) {
            m();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.t54 h(java.io.InputStream r8, android.graphics.BitmapFactory.Options r9, android.graphics.ColorSpace r10) {
        /*
            r7 = this;
            kk9 r0 = defpackage.e13.Y
            int r1 = r9.outWidth
            int r2 = r9.outHeight
            r3 = 0
            java.lang.Object r4 = r7.o
            com.facebook.imagepipeline.platform.PreverificationHelper r4 = (com.facebook.imagepipeline.platform.PreverificationHelper) r4
            if (r4 == 0) goto L17
            android.graphics.Bitmap$Config r5 = r9.inPreferredConfig
            boolean r4 = r4.shouldUseHardwareBitmapConfig(r5)
            if (r4 == 0) goto L17
            r4 = 1
            goto L18
        L17:
            r4 = r3
        L18:
            r5 = 0
            java.lang.Object r6 = r7.c
            cn0 r6 = (defpackage.cn0) r6
            if (r4 == 0) goto L22
            r9.inMutable = r3
            goto L3b
        L22:
            boolean r3 = r7.a
            if (r3 != 0) goto L3b
            int r1 = r7.i(r1, r2, r9)
            java.lang.Object r1 = r6.get(r1)
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            if (r1 == 0) goto L33
            goto L3c
        L33:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "BitmapPool.get returned null"
            r7.<init>(r8)
            throw r7
        L3b:
            r1 = r5
        L3c:
            r9.inBitmap = r1
            if (r10 != 0) goto L46
            android.graphics.ColorSpace$Named r10 = android.graphics.ColorSpace.Named.SRGB
            android.graphics.ColorSpace r10 = android.graphics.ColorSpace.get(r10)
        L46:
            r9.inPreferredColorSpace = r10
            java.lang.Object r10 = r7.X
            n0b r10 = (defpackage.n0b) r10
            java.lang.Object r2 = r10.h()
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            if (r2 != 0) goto L5c
            rt0 r2 = defpackage.d24.a
            r2 = 16384(0x4000, float:2.2959E-41)
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r2)
        L5c:
            byte[] r3 = r2.array()     // Catch: java.lang.Throwable -> L8b java.lang.RuntimeException -> L8d java.lang.IllegalArgumentException -> L8f
            r9.inTempStorage = r3     // Catch: java.lang.Throwable -> L8b java.lang.RuntimeException -> L8d java.lang.IllegalArgumentException -> L8f
            android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeStream(r8, r5, r9)     // Catch: java.lang.Throwable -> L8b java.lang.RuntimeException -> L8d java.lang.IllegalArgumentException -> L8f
            r10.g(r2)
            if (r1 == 0) goto L7b
            if (r1 == r8) goto L7b
            r6.g(r1)
            if (r8 == 0) goto L75
            r8.recycle()
        L75:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>()
            throw r7
        L7b:
            boolean r7 = r7.b
            if (r7 == 0) goto L86
            y76 r7 = defpackage.y76.c
            t54 r7 = defpackage.e13.p0(r8, r7, r0)
            return r7
        L86:
            t54 r7 = defpackage.e13.p0(r8, r6, r0)
            return r7
        L8b:
            r7 = move-exception
            goto Lb3
        L8d:
            r7 = move-exception
            goto L91
        L8f:
            r7 = move-exception
            goto L97
        L91:
            if (r1 == 0) goto L96
            r6.g(r1)     // Catch: java.lang.Throwable -> L8b
        L96:
            throw r7     // Catch: java.lang.Throwable -> L8b
        L97:
            if (r1 == 0) goto L9c
            r6.g(r1)     // Catch: java.lang.Throwable -> L8b
        L9c:
            r8.reset()     // Catch: java.lang.Throwable -> L8b java.io.IOException -> Lb2
            android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeStream(r8)     // Catch: java.lang.Throwable -> L8b java.io.IOException -> Lb2
            if (r8 == 0) goto Lb1
            smc r9 = defpackage.smc.j()     // Catch: java.lang.Throwable -> L8b java.io.IOException -> Lb2
            t54 r7 = defpackage.e13.p0(r8, r9, r0)     // Catch: java.lang.Throwable -> L8b java.io.IOException -> Lb2
            r10.g(r2)
            return r7
        Lb1:
            throw r7     // Catch: java.lang.Throwable -> L8b java.io.IOException -> Lb2
        Lb2:
            throw r7     // Catch: java.lang.Throwable -> L8b
        Lb3:
            r10.g(r2)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lga.h(java.io.InputStream, android.graphics.BitmapFactory$Options, android.graphics.ColorSpace):t54");
    }

    public int i(int i, int i2, BitmapFactory.Options options) {
        Bitmap.Config config = options.outConfig;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return mn0.c(i, i2, config);
    }

    public ArrayList j(ViewGroup viewGroup) {
        HashSet hashSet = new HashSet((HashSet) this.o);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof iw7) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public int l() {
        if (this.a) {
            HashSet hashSet = (HashSet) this.o;
            if (!hashSet.isEmpty()) {
                return ((Integer) hashSet.iterator().next()).intValue();
            }
        }
        return -1;
    }

    public void m() {
        mod modVar = (mod) this.X;
        if (modVar != null) {
            new HashSet((HashSet) this.o);
            ChipGroup chipGroup = (ChipGroup) modVar.b;
            hx2 hx2Var = chipGroup.y0;
            if (hx2Var != null) {
                chipGroup.z0.j(chipGroup);
                b2b b2bVar = (b2b) hx2Var;
                ChipGroup chipGroup2 = (ChipGroup) b2bVar.c;
                if (chipGroup2.z0.a) {
                    int checkedChipId = chipGroup2.getCheckedChipId();
                    ef9 ef9Var = (ef9) ((gx2) b2bVar.b);
                    ef9Var.getClass();
                    for (int i = 0; i < chipGroup.getChildCount(); i++) {
                        View childAt = chipGroup.getChildAt(i);
                        childAt.setClickable(childAt.getId() != checkedChipId);
                    }
                    ef9Var.B();
                    ef9Var.o(new jv1(5, ef9Var));
                }
            }
        }
    }

    public boolean n(iw7 iw7Var, boolean z) {
        int id = iw7Var.getId();
        HashSet hashSet = (HashSet) this.o;
        if (!hashSet.contains(Integer.valueOf(id))) {
            return false;
        }
        if (z && hashSet.size() == 1 && hashSet.contains(Integer.valueOf(id))) {
            iw7Var.setChecked(true);
            return false;
        }
        boolean zRemove = hashSet.remove(Integer.valueOf(id));
        if (iw7Var.isChecked()) {
            iw7Var.setChecked(false);
        }
        return zRemove;
    }

    @Override // defpackage.bw9
    public void onError(Throwable th) {
        boolean z = this.a;
        bw9 bw9Var = (bw9) this.c;
        if (z) {
            if (this.b) {
                xs7.F(th);
                return;
            } else {
                bw9Var.onError(th);
                return;
            }
        }
        this.a = true;
        try {
            nv9 nv9Var = (nv9) ((j26) this.o).mo45apply(th);
            if (nv9Var != null) {
                nv9Var.a(this);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Observable is null");
            nullPointerException.initCause(th);
            bw9Var.onError(nullPointerException);
        } catch (Throwable th2) {
            ek8.a0(th2);
            bw9Var.onError(new CompositeException(th, th2));
        }
    }

    public lga(bw9 bw9Var, i95 i95Var) {
        this.c = bw9Var;
        this.o = i95Var;
        this.X = new bw1(2);
    }

    public lga(cn0 cn0Var, n0b n0bVar, kp0 kp0Var) {
        this.o = new PreverificationHelper();
        this.c = cn0Var;
        if (cn0Var instanceof sp4) {
            this.a = kp0Var.a;
            this.b = kp0Var.b;
        }
        this.X = n0bVar;
    }

    public lga(Context context, String str, ope opeVar, boolean z, boolean z2) {
        this.c = context;
        this.o = str;
        this.X = opeVar;
        this.a = z;
        this.b = z2;
    }
}
