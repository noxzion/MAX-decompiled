package defpackage;

import java.util.Collections;
import java.util.regex.Matcher;
import org.json.HTTP;
import org.webrtc.PeerConnection;
import org.webrtc.SessionDescription;

/* loaded from: classes2.dex */
public final /* synthetic */ class mla implements pf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zla b;
    public final /* synthetic */ SessionDescription c;

    public /* synthetic */ mla(zla zlaVar, SessionDescription sessionDescription, int i) {
        this.a = i;
        this.b = zlaVar;
        this.c = sessionDescription;
    }

    @Override // defpackage.pf3
    public final void accept(Object obj) throws NumberFormatException {
        String strGroup;
        switch (this.a) {
            case 0:
                PeerConnection peerConnection = (PeerConnection) obj;
                zla zlaVar = this.b;
                zlaVar.getClass();
                SessionDescription sessionDescription = this.c;
                String strC = sessionDescription.description;
                xwb xwbVar = zlaVar.O0;
                xie.o(strC, xwbVar);
                if (zlaVar.L0 != 2) {
                    strC = zlaVar.d(strC, true);
                }
                boolean z = zlaVar.Y;
                axb axbVar = zlaVar.N0;
                if (z) {
                    strC = xie.C(xie.e(strC, "dred", "100", axbVar, xwbVar), Collections.singletonList("opus"), axbVar, xwbVar);
                }
                Integer num = zlaVar.Z;
                if (num != null) {
                    strC = xie.e(strC, "minptime", String.valueOf(num.intValue()), axbVar, xwbVar);
                }
                Integer num2 = zlaVar.w0;
                if (num2 != null) {
                    strC = xie.e(strC, "maxptime", String.valueOf(num2.intValue()), axbVar, xwbVar);
                }
                if (zlaVar.o) {
                    strC = xie.C(strC, Collections.singletonList("red"), axbVar, xwbVar);
                }
                String strI = me4.i(strC, strC.endsWith("\n") ? "" : HTTP.CRLF, "a=animoji:2\r\n");
                if (!zlaVar.X) {
                    strI = xie.e(strI, "usedtx", String.valueOf(1), axbVar, xwbVar);
                }
                SessionDescription sessionDescription2 = new SessionDescription(sessionDescription.type, strI);
                xwbVar.log("PCRTCClient", zlaVar.toString() + ": set local sdp from " + sessionDescription2.type);
                peerConnection.setLocalDescription(new vla(zlaVar, sessionDescription2, 0), sessionDescription2);
                break;
            default:
                zla zlaVar2 = this.b;
                SessionDescription sessionDescription3 = this.c;
                PeerConnection peerConnection2 = (PeerConnection) obj;
                zlaVar2.getClass();
                String str = sessionDescription3.description;
                xie.o(str, zlaVar2.O0);
                if (!zlaVar2.v1 && zlaVar2.k1 != null) {
                    if (zla.A1.matcher(str).find()) {
                        zlaVar2.O0.log("PCRTCClient", zlaVar2.toString() + ": remote sdp supports h264 decoding");
                    } else {
                        zlaVar2.O0.log("PCRTCClient", zlaVar2.toString() + ": remote does not support h264 decoding");
                        zlaVar2.k1.m(Float.valueOf(zlaVar2.w1), Float.valueOf(zlaVar2.x1));
                    }
                }
                SessionDescription sessionDescription4 = new SessionDescription(sessionDescription3.type, zlaVar2.d(str, false));
                if (zlaVar2.x0.c == null) {
                    Matcher matcher = zla.B1.matcher(sessionDescription3.description);
                    int i = 1;
                    if (matcher.find() && (strGroup = matcher.group(1)) != null) {
                        i = Integer.parseInt(strGroup);
                    }
                    zlaVar2.P0.getClass();
                    int iMin = Math.min(i, 2);
                    zlaVar2.O0.log("PCRTCClient", zlaVar2.toString() + ": set animoji protocol version: " + iMin + "(local: 2, remote: " + i + ")");
                    kj kjVar = zlaVar2.x0;
                    if (kjVar.c != null) {
                        Throwable th = new Throwable("Resetting animoji protocol version");
                        xwb xwbVar2 = (xwb) kjVar.a.b;
                        String message = th.getMessage();
                        if (message == null) {
                            message = "animoji error";
                        }
                        xwbVar2.logException("AniSend", message, th);
                    }
                    kjVar.c = Integer.valueOf(iMin);
                    lt4 lt4Var = kjVar.g;
                    if (lt4Var != null) {
                        lt4Var.a();
                    }
                }
                zlaVar2.O0.log("PCRTCClient", zlaVar2.toString() + ": set remote sdp from " + sessionDescription3.type);
                peerConnection2.setRemoteDescription(new vla(zlaVar2, sessionDescription4, 1), sessionDescription4);
                break;
        }
    }
}
