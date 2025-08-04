package defpackage;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.UdpDataSource$UdpDataSourceException;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public final class vte extends eh0 {
    public boolean A0;
    public int B0;
    public final int X;
    public final byte[] Y;
    public final DatagramPacket Z;
    public Uri w0;
    public DatagramSocket x0;
    public MulticastSocket y0;
    public InetAddress z0;

    public vte() {
        super(true);
        this.X = 8000;
        byte[] bArr = new byte[2000];
        this.Y = bArr;
        this.Z = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // defpackage.oz3
    public final long N(xz3 xz3Var) throws IOException {
        Uri uri = xz3Var.a;
        this.w0 = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.w0.getPort();
        d();
        try {
            this.z0 = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.z0, port);
            if (this.z0.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.y0 = multicastSocket;
                multicastSocket.joinGroup(this.z0);
                this.x0 = this.y0;
            } else {
                this.x0 = new DatagramSocket(inetSocketAddress);
            }
            this.x0.setSoTimeout(this.X);
            this.A0 = true;
            e(xz3Var);
            return -1L;
        } catch (IOException e) {
            throw new UdpDataSource$UdpDataSourceException(e, 2001);
        } catch (SecurityException e2) {
            throw new UdpDataSource$UdpDataSourceException(e2, 2006);
        }
    }

    @Override // defpackage.oz3
    public final void close() throws IOException {
        this.w0 = null;
        MulticastSocket multicastSocket = this.y0;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.z0;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.y0 = null;
        }
        DatagramSocket datagramSocket = this.x0;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.x0 = null;
        }
        this.z0 = null;
        this.B0 = 0;
        if (this.A0) {
            this.A0 = false;
            c();
        }
    }

    @Override // defpackage.oz3
    public final Uri getUri() {
        return this.w0;
    }

    @Override // defpackage.iz3
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.B0;
        DatagramPacket datagramPacket = this.Z;
        if (i3 == 0) {
            try {
                DatagramSocket datagramSocket = this.x0;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.B0 = length;
                b(length);
            } catch (SocketTimeoutException e) {
                throw new UdpDataSource$UdpDataSourceException(e, 2002);
            } catch (IOException e2) {
                throw new UdpDataSource$UdpDataSourceException(e2, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i4 = this.B0;
        int iMin = Math.min(i4, i2);
        System.arraycopy(this.Y, length2 - i4, bArr, i, iMin);
        this.B0 -= iMin;
        return iMin;
    }
}
