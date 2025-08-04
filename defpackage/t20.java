package defpackage;

import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import java.util.List;

/* loaded from: classes.dex */
public abstract class t20 {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.w20 a(android.media.AudioManager r6, defpackage.k20 r7) {
        /*
            x3a r7 = r7.b()
            java.lang.Object r7 = r7.b
            android.media.AudioAttributes r7 = (android.media.AudioAttributes) r7
            java.util.List r6 = defpackage.f4.x(r6, r7)
            w20 r7 = new w20
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.util.HashSet r2 = new java.util.HashSet
            r3 = 12
            int[] r3 = new int[]{r3}
            java.util.List r3 = defpackage.xie.f(r3)
            r2.<init>(r3)
            r0.put(r1, r2)
            r1 = 0
        L2b:
            int r2 = r6.size()
            if (r1 >= r2) goto L92
            java.lang.Object r2 = r6.get(r1)
            android.media.AudioProfile r2 = defpackage.p20.i(r2)
            int r3 = defpackage.p20.a(r2)
            r4 = 1
            if (r3 != r4) goto L41
            goto L8f
        L41:
            int r3 = defpackage.p20.y(r2)
            boolean r4 = defpackage.oze.L(r3)
            if (r4 != 0) goto L58
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            zs6 r5 = defpackage.w20.e
            boolean r4 = r5.containsKey(r4)
            if (r4 != 0) goto L58
            goto L8f
        L58:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            boolean r4 = r0.containsKey(r4)
            if (r4 == 0) goto L7b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r0.get(r3)
            java.util.Set r3 = (java.util.Set) r3
            r3.getClass()
            int[] r2 = defpackage.p20.x(r2)
            java.util.List r2 = defpackage.xie.f(r2)
            r3.addAll(r2)
            goto L8f
        L7b:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.util.HashSet r4 = new java.util.HashSet
            int[] r2 = defpackage.p20.x(r2)
            java.util.List r2 = defpackage.xie.f(r2)
            r4.<init>(r2)
            r0.put(r3, r4)
        L8f:
            int r1 = r1 + 1
            goto L2b
        L92:
            ts6 r6 = defpackage.ws6.i()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L9e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc3
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            u20 r2 = new u20
            java.lang.Object r3 = r1.getKey()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r1 = r1.getValue()
            java.util.Set r1 = (java.util.Set) r1
            r2.<init>(r3, r1)
            r6.a(r2)
            goto L9e
        Lc3:
            e8c r6 = r6.j()
            r7.<init>(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t20.a(android.media.AudioManager, k20):w20");
    }

    public static i30 b(AudioManager audioManager, k20 k20Var) {
        try {
            audioManager.getClass();
            List audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes((AudioAttributes) k20Var.b().b);
            if (audioDevicesForAttributes.isEmpty()) {
                return null;
            }
            return new i30((AudioDeviceInfo) audioDevicesForAttributes.get(0));
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
