package defpackage;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ru.ok.android.externcalls.sdk.audio.CallsAudioDeviceInfo;

/* loaded from: classes.dex */
public abstract class au7 {
    public static final ArrayList a(List list, int i, int i2, int i3) {
        ArrayList arrayListX0 = o23.x0(list, i, i);
        ArrayList arrayList = new ArrayList(q23.H(arrayListX0, 10));
        Iterator it = arrayListX0.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                p23.G();
                throw null;
            }
            arrayList.add(new dga((List) next, i4 + i3, i2));
            i4 = i5;
        }
        return arrayList;
    }

    public static final l31 b(CallsAudioDeviceInfo callsAudioDeviceInfo, boolean z) {
        int i = zt7.$EnumSwitchMapping$0[callsAudioDeviceInfo.getDeviceType().ordinal()];
        return i != 1 ? i != 2 ? (i == 3 || i == 4) ? new g31(callsAudioDeviceInfo, z) : i != 5 ? new j31(callsAudioDeviceInfo) : new i31(callsAudioDeviceInfo) : new h31(callsAudioDeviceInfo) : new k31(callsAudioDeviceInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.s91 c(defpackage.qja r30, boolean r31, boolean r32, boolean r33, defpackage.xk1 r34, defpackage.b65 r35, defpackage.le1 r36) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au7.c(qja, boolean, boolean, boolean, xk1, b65, le1):s91");
    }

    public static final yh1 d(eoc eocVar, qja qjaVar, Map map, boolean z) {
        aoc aocVar;
        le1 le1Var = (eocVar == null || (aocVar = eocVar.b) == null) ? null : aocVar.c;
        ne1 ne1Var = qjaVar.a;
        return new yh1(hhd.f(le1Var, ne1Var.getId()), ne1Var.m(), (eocVar != null ? eocVar.a : null) == foc.a, le1Var, !z, (qja) map.get(le1Var));
    }

    public static final ws7 e(s91 s91Var, u81 u81Var, xk1 xk1Var) {
        int i;
        SpannableStringBuilder spannableStringBuilderF;
        boolean z = u81Var.g;
        boolean z2 = z ? false : s91Var.Y;
        boolean z3 = u81Var.t;
        String str = s91Var.b;
        boolean z4 = s91Var.w0;
        boolean z5 = u81Var.m;
        hze hzeVar = s91Var.D0;
        boolean z6 = s91Var.A0;
        int i2 = s91Var.F0;
        if (z3 || z) {
            i = i2;
            spannableStringBuilderF = null;
        } else {
            i = i2;
            spannableStringBuilderF = xk1Var.f(z6, i2, str, z, z4, z5, hzeVar != null ? hzeVar.g : false, u81Var.e);
        }
        return new ws7(s91Var.X, str, s91Var.a, z2, z5, s91Var.Z, z4, hzeVar, z6, s91Var.z0, i, spannableStringBuilderF, s91Var.o);
    }

    public static final bga f(s91 s91Var, boolean z, boolean z2, boolean z3) {
        boolean z4 = z ? s91Var.Y : false;
        boolean z5 = (z2 || z3) ? s91Var.w0 : false;
        ize izeVar = z ? s91Var.E0 : null;
        if (izeVar == null) {
            izeVar = ize.o;
        }
        return new bga(s91Var.X, s91Var.b, s91Var.a, z4, s91Var.y0, z5, s91Var.D0, izeVar, s91Var.A0, s91Var.c);
    }
}
