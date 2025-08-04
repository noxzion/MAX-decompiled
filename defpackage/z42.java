package defpackage;

import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final /* synthetic */ class z42 implements of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ long o;

    public /* synthetic */ z42(long j, long j2) {
        this.a = 0;
        this.b = j;
        this.o = j2;
        this.c = null;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        long j = this.b;
        long j2 = this.o;
        Object obj2 = this.c;
        switch (this.a) {
            case 0:
                y52 y52Var = (y52) obj;
                String str = (String) obj2;
                udd.p("t52", "reactions, updateLastReaction chatId = %d, lastReactedMessageId = %d, lastREaction = %s", Long.valueOf(j), Long.valueOf(j2), str);
                if (j2 != 0) {
                    if (y52Var.n0 != j2) {
                        y52Var.n0 = j2;
                    }
                    String str2 = y52Var.o0;
                    if (str2 == null || !str2.equals(str)) {
                        y52Var.o0 = str;
                        break;
                    }
                } else {
                    y52Var.n0 = 0L;
                    y52Var.o0 = null;
                    break;
                }
                break;
            case 1:
                y52 y52Var2 = (y52) obj;
                y52Var2.getClass();
                y52Var2.m0 = new k62(this.o, (String) obj2, this.b);
                break;
            default:
                m00 m00Var = (m00) obj;
                to8 to8Var = (to8) obj2;
                to8Var.getClass();
                if (m00Var.e != null && j2 != 0) {
                    ((j2b) to8Var.c).b.getClass();
                    if (j2 >= ((int) r10.o(PmsKey.f76mindurationsaveaudiostarttime, 20))) {
                        if (j2 - j <= CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS) {
                            j = 0;
                        }
                        l00 l00Var = m00Var.e;
                        if (l00Var == null) {
                            l00Var = l00.j;
                        }
                        k00 k00VarA = l00Var.a();
                        k00VarA.g = j;
                        k00VarA.c = j2;
                        k00VarA.h = System.currentTimeMillis();
                        m00Var.e = new l00(k00VarA);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ z42(long j, String str, long j2) {
        this.a = 1;
        this.b = j;
        this.c = str;
        this.o = j2;
    }

    public /* synthetic */ z42(to8 to8Var, long j, long j2) {
        this.a = 2;
        this.c = to8Var;
        this.b = j;
        this.o = j2;
    }
}
