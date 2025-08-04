package defpackage;

import java.util.HashMap;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class bm9 extends ibe {
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bm9(dfa dfaVar, int i) {
        super(dfaVar);
        this.o = i;
    }

    @Override // defpackage.ibe
    public short N() {
        switch (this.o) {
            case 1:
                jk9 jk9Var = dfa.c;
                return (short) 80;
            case 2:
                jk9 jk9Var2 = dfa.c;
                return (short) 1;
            case 3:
                jk9 jk9Var3 = dfa.c;
                return (short) 16;
            case 4:
                jk9 jk9Var4 = dfa.c;
                return (short) 60;
            case 5:
                jk9 jk9Var5 = dfa.c;
                return (short) 43;
            case 6:
            case 7:
            case 13:
            default:
                return super.N();
            case 8:
                jk9 jk9Var6 = dfa.c;
                return (short) 97;
            case 9:
                jk9 jk9Var7 = dfa.c;
                return (short) 96;
            case 10:
                jk9 jk9Var8 = dfa.c;
                return (short) 193;
            case 11:
                jk9 jk9Var9 = dfa.c;
                return (short) 81;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                jk9 jk9Var10 = dfa.c;
                return (short) 119;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                jk9 jk9Var11 = dfa.c;
                return (short) 79;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                jk9 jk9Var12 = dfa.c;
                return (short) 83;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                jk9 jk9Var13 = dfa.c;
                return (short) 82;
        }
    }

    @Override // defpackage.ibe
    public int O() {
        switch (this.o) {
            case 2:
                return 0;
            default:
                return super.O();
        }
    }

    @Override // defpackage.ibe
    public boolean w() {
        switch (this.o) {
            case 2:
                return true;
            default:
                return super.w();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm9(int i, int i2) {
        super((dfa) null);
        this.o = 16;
        g(hr1.t(i), "type");
        g(i2, NewHtcHomeBadger.COUNT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm9(int i, long j, d10 d10Var, String str, String str2, String str3, String str4, String str5) {
        super((dfa) null);
        this.o = 3;
        if (str != null) {
            s("firstName", str);
        }
        if (str2 != null) {
            s("lastName", str2);
        }
        if (str3 != null) {
            s("photoToken", str3);
        }
        if (j != 0) {
            n(j, "photoId");
        }
        if (d10Var != null) {
            p("crop", d10Var.a());
        }
        if (!r1g.p(str4)) {
            s("description", str4.equals("$REMOVE$") ? "" : str4);
        }
        if (!r1g.p(str5)) {
            s("link", str5.equals("$REMOVE$") ? "" : str5);
        }
        s("avatarType", hr1.e(i));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm9(long j) {
        super((dfa) null);
        this.o = 5;
        if (j != 0) {
            n(j, "photoId");
            return;
        }
        throw new IllegalArgumentException("photoId must not be 0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm9(Boolean bool) {
        super((dfa) null);
        this.o = 1;
        g(1, NewHtcHomeBadger.COUNT);
        ((HashMap) this.b).put("profile", bool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm9(String str, long j, long j2, long j3) {
        super((dfa) null);
        this.o = 15;
        n(j, "videoId");
        if (j2 != 0) {
            n(j2, ApiProtocol.PARAM_CHAT_ID);
        }
        if (j3 > 0) {
            n(j3, "messageId");
        }
        if (r1g.p(str)) {
            return;
        }
        s(ApiProtocol.KEY_TOKEN, str);
    }
}
