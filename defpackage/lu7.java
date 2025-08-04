package defpackage;

import android.text.Spannable;
import android.text.Spanned;
import android.text.style.URLSpan;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class lu7 implements i83, i13, goe, oaa, vze, of3, gg9, gw3, kw9 {
    public static final lu7 a = new lu7();
    public static final lu7 b = new lu7();
    public static final lu7 c = new lu7();
    public static final lu7 o = new lu7();

    public static f91 a(String str) {
        return str.equals("action-open-call") ? b91.a : str.equals("action-accept-call") ? w81.a : str.equals("action-finished-call") ? z81.a : str.equals("action-decline-call") ? y81.a : str.equals("action-open-incoming") ? c91.a : str.equals("action-join-link") ? a91.a : str.equals("action-microphone-state") ? x81.a : str.equals("action-rate-call") ? d91.a : e91.a;
    }

    public static on8 g(pda pdaVar) {
        return new on8(pdaVar.a().c().a.l, pdaVar.a().f().a.l, false, 3, false, false, 1008);
    }

    public static d8b k(String str) {
        pz4 pz4Var = d8b.Y;
        pz4Var.getClass();
        u1 u1Var = new u1(0, pz4Var);
        while (u1Var.hasNext()) {
            d8b d8bVar = (d8b) u1Var.next();
            if (hhd.f(d8bVar.a, str)) {
                return d8bVar;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static Spannable l(CharSequence charSequence, int i, boolean z, boolean z2, u16 u16Var) {
        if (!(charSequence instanceof Spannable) || charSequence.length() == 0) {
            return null;
        }
        Spanned spanned = (Spanned) charSequence;
        Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
        if (spans.length == 0) {
            return (Spannable) charSequence;
        }
        for (Object obj : spans) {
            if (obj instanceof efb) {
                efb efbVar = (efb) obj;
                efbVar.b = i;
                efbVar.c = z;
            } else if ((obj instanceof URLSpan) && !(obj instanceof nf7)) {
                Spannable spannable = (Spannable) charSequence;
                int spanStart = spannable.getSpanStart(obj);
                int spanEnd = spannable.getSpanEnd(obj);
                try {
                    ((Spannable) charSequence).removeSpan(obj);
                    ((Spannable) charSequence).setSpan(new nf7(((URLSpan) obj).getURL(), i, z, z2), spanStart, spanEnd, 33);
                } catch (Throwable unused) {
                }
            }
            if (u16Var != null) {
                u16Var.invoke(obj);
            }
        }
        return (Spannable) charSequence;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        xs7.F(new OnErrorNotImplementedException((Throwable) obj));
    }

    @Override // defpackage.kw9
    public utc b() {
        return new si5(-9223372036854775807L);
    }

    @Override // defpackage.kw9
    public void c(long j) {
    }

    @Override // defpackage.kw9
    public long d(q74 q74Var) {
        return -1L;
    }

    @Override // defpackage.gg9
    public void e(String str) {
        udd.q("RLottie", str);
    }

    @Override // defpackage.oaa
    public void f() {
        zu2.c.P1().b(":chats-search", null);
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        return kjd.r((Executor) uwbVar.f(new pjb(zte.class, Executor.class)));
    }

    @Override // defpackage.vze
    public int i(Object obj) {
        return ((jl8) obj).U();
    }

    @Override // defpackage.gg9
    public void j(String str, Throwable th) {
        udd.s("RLottie", str, th);
    }

    @Override // defpackage.gg9
    public void o(Throwable th) {
        udd.s("RLottie", "fail!", th);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.i13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.lbe q(defpackage.ws8 r14) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu7.q(ws8):lbe");
    }
}
