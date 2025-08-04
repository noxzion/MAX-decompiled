package defpackage;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.webrtc.DataChannel;
import ru.ok.android.webrtc.protocol.exceptions.RtcInternalHandleException;

/* loaded from: classes2.dex */
public final class az3 {
    public final DataChannel a;
    public final xwb b;
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();

    public az3(DataChannel dataChannel, xwb xwbVar) {
        this.a = dataChannel;
        this.b = xwbVar;
        dataChannel.registerObserver(new nu7((Object) this, (Object) dataChannel, false));
    }

    public final void a(nhc nhcVar) {
        if (nhcVar == null) {
            throw new IllegalArgumentException("Illegal 'listener' value: null");
        }
        this.d.add(nhcVar);
    }

    public final boolean b() {
        return this.a.state() == DataChannel.State.OPEN;
    }

    public final void c(nhc nhcVar) {
        if (nhcVar == null) {
            throw new IllegalArgumentException("Illegal 'listener' value: null");
        }
        this.d.remove(nhcVar);
    }

    public final void d(ByteBuffer... byteBufferArr) {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            try {
                ((nhc) it.next()).getClass();
            } catch (Throwable th) {
                this.b.reportException("DataChannelRtcTransport", "rtc.datachannel.listen.send", new RtcInternalHandleException(th));
            }
        }
        this.a.sendMultiple(true, byteBufferArr);
    }

    public final boolean e(int i, byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("Illegal 'command' value: null");
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            try {
                ((nhc) it.next()).getClass();
                ByteBuffer.wrap(bArr);
            } catch (Throwable th) {
                this.b.reportException("DataChannelRtcTransport", "rtc.datachannel.listen.send", new RtcInternalHandleException(th));
            }
        }
        return this.a.send(new DataChannel.Buffer(ByteBuffer.wrap(bArr), i == 2));
    }
}
