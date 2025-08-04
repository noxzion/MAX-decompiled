package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseArray;
import java.util.Objects;

/* loaded from: classes.dex */
public final class w20 {
    public static final w20 c = new w20(ws6.n(u20.d));
    public static final e8c d;
    public static final zs6 e;
    public final SparseArray a = new SparseArray();
    public final int b;

    static {
        Object[] objArr = {2, 5, 6};
        e07.n(3, objArr);
        d = ws6.h(3, objArr);
        jn jnVar = new jn(4);
        jnVar.I(5, 6);
        jnVar.I(17, 6);
        jnVar.I(7, 6);
        jnVar.I(30, 10);
        jnVar.I(18, 6);
        jnVar.I(6, 8);
        jnVar.I(8, 8);
        jnVar.I(14, 8);
        e = jnVar.k();
    }

    public w20(e8c e8cVar) {
        for (int i = 0; i < e8cVar.o; i++) {
            u20 u20Var = (u20) e8cVar.get(i);
            this.a.put(u20Var.a, u20Var);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            iMax = Math.max(iMax, ((u20) this.a.valueAt(i2)).b);
        }
        this.b = iMax;
    }

    public static e8c a(int i, int[] iArr) {
        ts6 ts6VarI = ws6.i();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            ts6VarI.a(new u20(i2, i));
        }
        return ts6VarI.j();
    }

    public static w20 b(Context context, k20 k20Var, i30 i30Var) {
        return c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), k20Var, i30Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.w20 c(android.content.Context r5, android.content.Intent r6, defpackage.k20 r7, defpackage.i30 r8) {
        /*
            java.lang.String r0 = "audio"
            java.lang.Object r0 = r5.getSystemService(r0)
            r0.getClass()
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            r1 = 33
            if (r8 == 0) goto L10
            goto L1a
        L10:
            int r8 = defpackage.oze.a
            if (r8 < r1) goto L19
            i30 r8 = defpackage.t20.b(r0, r7)
            goto L1a
        L19:
            r8 = 0
        L1a:
            int r2 = defpackage.oze.a
            java.lang.String r3 = "android.hardware.type.automotive"
            r4 = 23
            if (r2 < r1) goto L39
            boolean r1 = defpackage.oze.P(r5)
            if (r1 != 0) goto L34
            if (r2 < r4) goto L39
            android.content.pm.PackageManager r1 = r5.getPackageManager()
            boolean r1 = r1.hasSystemFeature(r3)
            if (r1 == 0) goto L39
        L34:
            w20 r5 = defpackage.t20.a(r0, r7)
            return r5
        L39:
            if (r2 < r4) goto L44
            boolean r8 = defpackage.q20.b(r0, r8)
            if (r8 == 0) goto L44
            w20 r5 = defpackage.w20.c
            return r5
        L44:
            ft6 r8 = new ft6
            r0 = 4
            r8.<init>(r0)
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.a(r0)
            r0 = 29
            r1 = 10
            if (r2 < r0) goto L83
            boolean r0 = defpackage.oze.P(r5)
            if (r0 != 0) goto L6a
            if (r2 < r4) goto L83
            android.content.pm.PackageManager r0 = r5.getPackageManager()
            boolean r0 = r0.hasSystemFeature(r3)
            if (r0 == 0) goto L83
        L6a:
            ws6 r5 = defpackage.s20.a(r7)
            r8.k(r5)
            w20 r5 = new w20
            gt6 r6 = r8.l()
            int[] r6 = defpackage.xie.H(r6)
            e8c r6 = a(r1, r6)
            r5.<init>(r6)
            return r5
        L83:
            android.content.ContentResolver r5 = r5.getContentResolver()
            java.lang.String r7 = "use_external_surround_sound_flag"
            r0 = 0
            int r7 = android.provider.Settings.Global.getInt(r5, r7, r0)
            r2 = 1
            if (r7 != r2) goto L93
            r7 = r2
            goto L94
        L93:
            r7 = r0
        L94:
            if (r7 != 0) goto La8
            java.lang.String r3 = defpackage.oze.c
            java.lang.String r4 = "Amazon"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto La8
            java.lang.String r4 = "Xiaomi"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto Lb5
        La8:
            java.lang.String r3 = "external_surround_sound_enabled"
            int r5 = android.provider.Settings.Global.getInt(r5, r3, r0)
            if (r5 != r2) goto Lb5
            e8c r5 = defpackage.w20.d
            r8.k(r5)
        Lb5:
            if (r6 == 0) goto Le8
            if (r7 != 0) goto Le8
            java.lang.String r5 = "android.media.extra.AUDIO_PLUG_STATE"
            int r5 = r6.getIntExtra(r5, r0)
            if (r5 != r2) goto Le8
            java.lang.String r5 = "android.media.extra.ENCODINGS"
            int[] r5 = r6.getIntArrayExtra(r5)
            if (r5 == 0) goto Ld0
            java.util.List r5 = defpackage.xie.f(r5)
            r8.k(r5)
        Ld0:
            w20 r5 = new w20
            gt6 r7 = r8.l()
            int[] r7 = defpackage.xie.H(r7)
            java.lang.String r8 = "android.media.extra.MAX_CHANNEL_COUNT"
            int r6 = r6.getIntExtra(r8, r1)
            e8c r6 = a(r6, r7)
            r5.<init>(r6)
            return r5
        Le8:
            w20 r5 = new w20
            gt6 r6 = r8.l()
            int[] r6 = defpackage.xie.H(r6)
            e8c r6 = a(r1, r6)
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w20.c(android.content.Context, android.content.Intent, k20, i30):w20");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair d(defpackage.k20 r14, defpackage.xu5 r15) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w20.d(k20, xu5):android.util.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0019 A[EDGE_INSN: B:13:0x0019->B:27:0x004a BREAK  A[LOOP:0: B:21:0x0032->B:25:0x0047]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L4
            return r0
        L4:
            boolean r1 = r9 instanceof defpackage.w20
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            w20 r9 = (defpackage.w20) r9
            android.util.SparseArray r1 = r8.a
            android.util.SparseArray r3 = r9.a
            int r4 = defpackage.oze.a
            if (r1 != 0) goto L17
            if (r3 != 0) goto L19
            goto L49
        L17:
            if (r3 != 0) goto L1b
        L19:
            r1 = r2
            goto L4a
        L1b:
            int r4 = defpackage.oze.a
            r5 = 31
            if (r4 < r5) goto L26
            boolean r1 = defpackage.c88.z(r1, r3)
            goto L4a
        L26:
            int r4 = r1.size()
            int r5 = r3.size()
            if (r4 == r5) goto L31
            goto L19
        L31:
            r5 = r2
        L32:
            if (r5 >= r4) goto L49
            int r6 = r1.keyAt(r5)
            java.lang.Object r7 = r1.valueAt(r5)
            java.lang.Object r6 = r3.get(r6)
            boolean r6 = java.util.Objects.equals(r7, r6)
            if (r6 != 0) goto L47
            goto L19
        L47:
            int r5 = r5 + r0
            goto L32
        L49:
            r1 = r0
        L4a:
            if (r1 == 0) goto L53
            int r8 = r8.b
            int r9 = r9.b
            if (r8 != r9) goto L53
            goto L54
        L53:
            r0 = r2
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w20.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iContentHashCode;
        SparseArray sparseArray = this.a;
        if (oze.a >= 31) {
            iContentHashCode = sparseArray.contentHashCode();
        } else {
            int iHashCode = 17;
            for (int i = 0; i < sparseArray.size(); i++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i)) + ((sparseArray.keyAt(i) + (iHashCode * 31)) * 31);
            }
            iContentHashCode = iHashCode;
        }
        return (iContentHashCode * 31) + this.b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + "]";
    }
}
