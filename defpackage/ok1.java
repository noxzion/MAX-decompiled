package defpackage;

import java.util.ArrayList;
import java.util.Set;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class ok1 {
    public static final Set o;
    public final otf a;
    public final xwb b;
    public final bae c;
    public final mk9 d;
    public final ea6 e;
    public final otf f;
    public final eje g;
    public final k2e h = new k2e();
    public final h2d i = new h2d(3);
    public final hi2 j;
    public final pb5 k;
    public final w4g l;
    public final ydc m;
    public final cqc n;

    static {
        String str;
        int[] iArrW = hr1.w(30);
        ArrayList arrayList = new ArrayList(iArrW.length);
        for (int i : iArrW) {
            switch (i) {
                case 1:
                    str = "rtt";
                    break;
                case 2:
                    str = "ss_freeze_count";
                    break;
                case 3:
                    str = "ss_total_freezes_duration";
                    break;
                case 4:
                    str = "cpu_usage_percent_total";
                    break;
                case 5:
                    str = "battery_level_change";
                    break;
                case 6:
                    str = "inserted_audio_samples_for_deceleration";
                    break;
                case 7:
                    str = "removed_audio_samples_for_acceleration";
                    break;
                case 8:
                    str = "concealed_audio_samples";
                    break;
                case 9:
                    str = "jitter_audio";
                    break;
                case 10:
                    str = "concealed_silent_audio_samples";
                    break;
                case 11:
                    str = "concealment_audio_avg_size";
                    break;
                case Protos.Attaches.Attach.PRESENT /* 12 */:
                    str = "audio_loss";
                    break;
                case 13:
                    str = "nack_sent";
                    break;
                case Protos.Attaches.Attach.LOCATION /* 14 */:
                    str = "pli_sent";
                    break;
                case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                    str = "fir_sent";
                    break;
                case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                    str = "frames_decoded";
                    break;
                case LangUtils.HASH_SEED /* 17 */:
                    str = "frames_dropped";
                    break;
                case 18:
                    str = "jitter_video";
                    break;
                case 19:
                    str = "interframe_delay_variance";
                    break;
                case 20:
                    str = "freeze_count";
                    break;
                case 21:
                    str = "total_freezes_duration";
                    break;
                case 22:
                    str = "video_loss";
                    break;
                case 23:
                    str = "nack_received";
                    break;
                case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                    str = "pli_received";
                    break;
                case 25:
                    str = "fir_received";
                    break;
                case 26:
                    str = "adaptation_changes";
                    break;
                case 27:
                    str = "frames_encoded";
                    break;
                case 28:
                    str = "br_encode";
                    break;
                case 29:
                    str = "br_transmit";
                    break;
                case 30:
                    str = "br_retransmit";
                    break;
                default:
                    throw null;
            }
            arrayList.add(str);
        }
        o = o23.w0(arrayList);
    }

    public ok1(otf otfVar, xwb xwbVar, bae baeVar, mk9 mk9Var, ea6 ea6Var, otf otfVar2, fje fjeVar) {
        this.a = otfVar;
        this.b = xwbVar;
        this.c = baeVar;
        this.d = mk9Var;
        this.e = ea6Var;
        this.f = otfVar2;
        this.g = fjeVar;
        this.j = new hi2(xwbVar);
        pb5 pb5Var = new pb5();
        pb5Var.a = new afc();
        pb5Var.b = new le4(0);
        pb5Var.c = new le4(0);
        pb5Var.o = new le4(0);
        pb5Var.X = new le4(0);
        pb5Var.Y = new ygd();
        this.k = pb5Var;
        this.l = new w4g(11);
        this.m = new ydc(9);
        this.n = new cqc();
    }
}
