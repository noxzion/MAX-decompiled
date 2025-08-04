package defpackage;

import android.net.Uri;
import android.view.View;
import java.util.BitSet;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class pp2 extends chd {
    public static o32 H(oi2 oi2Var) {
        int iOrdinal = oi2Var.ordinal();
        if (iOrdinal == 0) {
            return o32.a;
        }
        if (iOrdinal == 1) {
            return o32.b;
        }
        if (iOrdinal == 2) {
            return o32.c;
        }
        if (iOrdinal == 3) {
            return o32.o;
        }
        if (iOrdinal == 4) {
            return o32.X;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(pi2 pi2Var) {
        p32 p32Var = (p32) this.a;
        int id = p32Var.getId();
        p32Var.setId(Long.hashCode(pi2Var.a));
        p32Var.setTitle(pi2Var.c);
        CharSequence charSequence = pi2Var.Y;
        if (!(!(charSequence == null || h0e.c0(charSequence)))) {
            charSequence = null;
        }
        if (charSequence == null) {
            charSequence = pi2Var.X;
        }
        p32Var.setSubtitle(charSequence);
        p32Var.setTyping(pi2Var.Z);
        p32Var.setPinned(pi2Var.F0 != 0);
        p32Var.setMuted(pi2Var.C0);
        p32Var.setOnline(pi2Var.x0);
        p32Var.setCallBadge(pi2Var.K0);
        p32Var.setVerified(pi2Var.y0);
        p32Var.setMention(pi2Var.E0);
        p32Var.setReaction(pi2Var.D0);
        p32Var.setTime(pi2Var.w0);
        p32Var.f(pi2Var.B0, id == p32Var.getId());
        p32Var.setStatus(H(pi2Var.A0));
        Uri uri = pi2Var.b;
        if (uri == null) {
            p32Var.d(pi2Var.I0, Long.valueOf(pi2Var.H0));
        } else {
            p32Var.setAvatar(uri);
        }
    }

    @Override // defpackage.chd
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final void B(pi2 pi2Var, Object obj) {
        ni2 ni2Var = obj instanceof ni2 ? (ni2) obj : null;
        if (ni2Var == null) {
            A(pi2Var);
            return;
        }
        BitSet bitSet = (BitSet) ni2Var.b;
        boolean z = bitSet.get(1);
        View view = this.a;
        if (z) {
            Uri uri = pi2Var.b;
            if (uri == null) {
                ((p32) view).d(pi2Var.I0, Long.valueOf(pi2Var.H0));
            } else {
                ((p32) view).setAvatar(uri);
            }
        }
        if (bitSet.get(0)) {
            ((p32) view).setOnline(pi2Var.x0);
        }
        if (bitSet.get(2)) {
            ((p32) view).setTitle(pi2Var.c);
        }
        if (bitSet.get(4)) {
            p32 p32Var = (p32) view;
            CharSequence charSequence = pi2Var.Y;
            CharSequence charSequence2 = (charSequence == null || h0e.c0(charSequence)) ^ true ? charSequence : null;
            if (charSequence2 == null) {
                charSequence2 = pi2Var.X;
            }
            p32Var.setSubtitle(charSequence2);
        }
        if (bitSet.get(5)) {
            ((p32) view).setTyping(pi2Var.Z);
        }
        if (bitSet.get(6)) {
            ((p32) view).setTime(pi2Var.w0);
        }
        if (bitSet.get(8)) {
            ((p32) view).setStatus(H(pi2Var.A0));
        }
        if (bitSet.get(9)) {
            ((p32) view).f(pi2Var.B0, true);
        }
        if (bitSet.get(10)) {
            ((p32) view).setMuted(pi2Var.C0);
        }
        if (bitSet.get(11)) {
            ((p32) view).setReaction(pi2Var.D0);
        }
        if (bitSet.get(12)) {
            ((p32) view).setMention(pi2Var.E0);
        }
        if (bitSet.get(13)) {
            ((p32) view).setPinned(pi2Var.F0 != 0);
        }
        if (bitSet.get(14)) {
            ((p32) view).setCallBadge(pi2Var.K0);
        }
    }
}
