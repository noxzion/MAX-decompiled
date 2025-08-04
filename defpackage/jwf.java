package defpackage;

import android.app.Activity;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.SystemClock;
import com.android.installreferrer.api.ReferrerDetails;
import com.my.tracker.MyTracker;
import com.my.tracker.MyTrackerAttribution;
import com.my.tracker.obfuscated.a;
import com.my.tracker.obfuscated.a0;
import com.my.tracker.obfuscated.b1;
import com.my.tracker.obfuscated.i;
import com.my.tracker.obfuscated.t;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.webrtc.EncodedImage;
import org.webrtc.JniCommon;

/* loaded from: classes.dex */
public final /* synthetic */ class jwf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jwf(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r24 r24Var;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo[] mediaCodecInfoArr;
        int i;
        r24 r24Var2;
        switch (this.a) {
            case 0:
                ((a) this.b).a((Activity) this.c);
                break;
            case 1:
                ((a0) this.b).b((ReferrerDetails) this.c);
                break;
            case 2:
                Throwable th = (Throwable) this.c;
                jj7 jj7Var = (jj7) this.b;
                Iterator it = ((CopyOnWriteArrayList) jj7Var.b).iterator();
                while (it.hasNext()) {
                    ehc ehcVar = (ehc) it.next();
                    try {
                        ehcVar.getClass();
                        ehcVar.b.log(ehcVar.a, "<- [?]: " + th);
                    } catch (Throwable th2) {
                        ((xwb) jj7Var.a).reportException("CallsListeners", "rtc.command.handle.listeners.oncommanderror", th2);
                    }
                }
                break;
            case 3:
                nxf nxfVar = (nxf) this.b;
                qwf qwfVar = (qwf) this.c;
                nxfVar.l.incrementAndGet();
                nxfVar.u.a();
                int i2 = qwfVar.b;
                long j = i2;
                long j2 = nxfVar.h;
                if (j != 1 + j2 && j2 != -1 && i2 != 0) {
                    xwb xwbVar = nxfVar.a;
                    StringBuilder sb = new StringBuilder("dropping ");
                    sb.append(qwfVar.b);
                    sb.append(" due to seq (");
                    xwbVar.log("DecoderWrapper", wn6.k(sb, nxfVar.h, ")"));
                    nxfVar.n.incrementAndGet();
                    break;
                } else {
                    int i3 = 0;
                    if ((qwfVar.a & 1) != 0) {
                        ew ewVar = nxfVar.A;
                        ((fje) ((eje) ewVar.b)).getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        Long l = (Long) ewVar.c;
                        if (l != null) {
                            long jLongValue = jElapsedRealtime - l.longValue();
                            if (jLongValue > 1000) {
                                zz5 zz5Var = (zz5) ewVar.o;
                                ewVar.o = new zz5(zz5Var.a + 1, zz5Var.b + jLongValue);
                            }
                        }
                        ewVar.c = Long.valueOf(jElapsedRealtime);
                        if (nxfVar.f != null) {
                            nxfVar.a.log("DecoderWrapper", "received start @ seq " + qwfVar.b + " queue: " + nxfVar.f.c);
                            nxfVar.n.incrementAndGet();
                        }
                        nxfVar.m.incrementAndGet();
                        nxfVar.b();
                        nxfVar.f = new iw9(nxfVar, qwfVar);
                    } else {
                        iw9 iw9Var = nxfVar.f;
                        if (iw9Var != null) {
                            iw9Var.d |= (qwfVar.a & 4) != 0;
                            while (true) {
                                int iMin = Math.min(qwfVar.e.remaining(), ((nxf) iw9Var.f).c.length);
                                if (iMin == 0) {
                                    iw9Var.c++;
                                } else {
                                    qwfVar.e.get(((nxf) iw9Var.f).c, 0, iMin);
                                    ((ByteArrayOutputStream) iw9Var.e).write(((nxf) iw9Var.f).c, 0, iMin);
                                }
                            }
                        }
                    }
                    if ((qwfVar.a & 2) != 0) {
                        nxfVar.o.incrementAndGet();
                        nxfVar.v.a();
                        iw9 iw9Var2 = nxfVar.f;
                        if (iw9Var2 == null) {
                            nxfVar.a.log("DecoderWrapper", "unexpected: trying to deliver 0 packets as frame");
                        } else {
                            int i4 = iw9Var2.b;
                            if (i4 != nxfVar.D || (r24Var2 = nxfVar.g) == null || r24Var2.w0) {
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                long j3 = nxfVar.i;
                                if (j3 == 0 || jElapsedRealtime2 - j3 >= nxf.G) {
                                    nxfVar.i = jElapsedRealtime2;
                                    String str = ixf.a[hr1.t(i4)] != 1 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                    MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                                    int length = codecInfos.length;
                                    int i5 = 0;
                                    MediaCodecInfo mediaCodecInfo = null;
                                    MediaCodecInfo mediaCodecInfo2 = null;
                                    while (i5 < length) {
                                        MediaCodecInfo mediaCodecInfo3 = codecInfos[i5];
                                        if (!mediaCodecInfo3.isEncoder()) {
                                            String[] supportedTypes = mediaCodecInfo3.getSupportedTypes();
                                            int length2 = supportedTypes.length;
                                            int i6 = i3;
                                            while (i6 < length2) {
                                                if (supportedTypes[i6].equalsIgnoreCase(str)) {
                                                    String name = mediaCodecInfo3.getName();
                                                    String[] strArr = nxf.F;
                                                    mediaCodecInfoArr = codecInfos;
                                                    int length3 = strArr.length;
                                                    i = length;
                                                    int i7 = 0;
                                                    while (true) {
                                                        if (i7 < length3) {
                                                            int i8 = length3;
                                                            if (!name.startsWith(strArr[i7])) {
                                                                i7++;
                                                                length3 = i8;
                                                            }
                                                        } else if (mediaCodecInfo == null) {
                                                            mediaCodecInfo = mediaCodecInfo3;
                                                        }
                                                    }
                                                    if (mediaCodecInfo2 == null) {
                                                        mediaCodecInfo2 = mediaCodecInfo3;
                                                    }
                                                } else {
                                                    mediaCodecInfoArr = codecInfos;
                                                    i = length;
                                                }
                                                i6++;
                                                codecInfos = mediaCodecInfoArr;
                                                length = i;
                                            }
                                        }
                                        i5++;
                                        codecInfos = codecInfos;
                                        length = length;
                                        i3 = 0;
                                    }
                                    if (mediaCodecInfo == null) {
                                        mediaCodecInfo = mediaCodecInfo2;
                                    }
                                    if (mediaCodecInfo != null) {
                                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                                        if (capabilitiesForType != null && (videoCapabilities = capabilitiesForType.getVideoCapabilities()) != null) {
                                            nxfVar.a.log("DecoderWrapper", "selecting " + mediaCodecInfo.getName());
                                            Integer num = (Integer) videoCapabilities.getSupportedWidths().getUpper();
                                            int i9 = (Integer) videoCapabilities.getSupportedHeightsFor(num.intValue()).getUpper();
                                            if (i9 == null) {
                                                i9 = 240;
                                            }
                                            nxfVar.j = num;
                                            nxfVar.k = i9;
                                            nxfVar.a.log("DecoderWrapper", "supports up to " + num + "x" + i9);
                                        }
                                        r24 r24Var3 = nxfVar.g;
                                        if (r24Var3 != null) {
                                            r24Var3.a();
                                            nxfVar.g = null;
                                            nxfVar.D = 0;
                                        }
                                        nxfVar.D = i4;
                                        nxfVar.g = new r24(nxfVar, i4, nxfVar.b, nxfVar.a);
                                    }
                                }
                            }
                            if (nxfVar.g != null) {
                                if (nxfVar.z.get() > 4000000) {
                                    r24 r24Var4 = nxfVar.g;
                                    r24Var4.x0 = true;
                                    r24Var4.A0.set(r24Var4.z0.get());
                                    nxfVar.r.incrementAndGet();
                                    nxfVar.B = true;
                                } else {
                                    iw9 iw9Var3 = nxfVar.f;
                                    boolean z = iw9Var3.d;
                                    if (!nxfVar.B || z) {
                                        nxfVar.B = false;
                                        byte[] byteArray = ((ByteArrayOutputStream) iw9Var3.e).toByteArray();
                                        ByteBuffer byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(byteArray.length);
                                        byteBufferNativeAllocateByteBuffer.limit(byteArray.length);
                                        byteBufferNativeAllocateByteBuffer.put(byteArray);
                                        byteBufferNativeAllocateByteBuffer.rewind();
                                        nxfVar.y.incrementAndGet();
                                        nxfVar.z.addAndGet(byteBufferNativeAllocateByteBuffer.capacity());
                                        EncodedImage encodedImageCreateEncodedImage = EncodedImage.builder().setBuffer(byteBufferNativeAllocateByteBuffer, new lc(12)).setCaptureTimeNs(SystemClock.elapsedRealtimeNanos()).setEncodedWidth(nxfVar.j.intValue()).setEncodedHeight(nxfVar.k.intValue()).setFrameType(z ? EncodedImage.FrameType.VideoFrameKey : EncodedImage.FrameType.VideoFrameDelta).createEncodedImage();
                                        r24 r24Var5 = nxfVar.g;
                                        if (r24Var5 != null) {
                                            EncodedImage.FrameType frameType = encodedImageCreateEncodedImage.frameType;
                                            EncodedImage.FrameType frameType2 = EncodedImage.FrameType.VideoFrameKey;
                                            boolean z2 = frameType == frameType2;
                                            boolean z3 = !z2;
                                            if (r24Var5.x0 && z3) {
                                                r24Var5.D0.r.incrementAndGet();
                                                nxf nxfVar2 = r24Var5.D0;
                                                ByteBuffer byteBuffer = encodedImageCreateEncodedImage.buffer;
                                                nxfVar2.y.decrementAndGet();
                                                byteBuffer.rewind();
                                                nxfVar2.z.addAndGet(-byteBuffer.capacity());
                                                JniCommon.nativeFreeByteBuffer(byteBuffer);
                                            } else {
                                                int i10 = r24Var5.y0.get();
                                                if (i10 > 30 || (i10 > 25 && z3)) {
                                                    r24Var5.D0.r.incrementAndGet();
                                                    nxf nxfVar3 = r24Var5.D0;
                                                    ByteBuffer byteBuffer2 = encodedImageCreateEncodedImage.buffer;
                                                    nxfVar3.y.decrementAndGet();
                                                    byteBuffer2.rewind();
                                                    nxfVar3.z.addAndGet(-byteBuffer2.capacity());
                                                    JniCommon.nativeFreeByteBuffer(byteBuffer2);
                                                    r24Var5.x0 = true;
                                                    r24Var5.A0.set(r24Var5.z0.get());
                                                } else {
                                                    r24Var5.x0 = false;
                                                    if (z2) {
                                                        r24Var5.z0.incrementAndGet();
                                                    }
                                                    int i11 = r24Var5.z0.get();
                                                    r24Var5.y0.incrementAndGet();
                                                    r24Var5.X.post(new wg1(r24Var5, encodedImageCreateEncodedImage, i11, 5));
                                                }
                                            }
                                            if (encodedImageCreateEncodedImage.frameType == frameType2) {
                                                nxfVar.p.incrementAndGet();
                                            }
                                            if (encodedImageCreateEncodedImage.frameType == EncodedImage.FrameType.VideoFrameDelta) {
                                                nxfVar.q.incrementAndGet();
                                            }
                                        } else {
                                            nxfVar.y.decrementAndGet();
                                            byteBufferNativeAllocateByteBuffer.rewind();
                                            nxfVar.z.addAndGet(-byteBufferNativeAllocateByteBuffer.capacity());
                                            JniCommon.nativeFreeByteBuffer(byteBufferNativeAllocateByteBuffer);
                                            nxfVar.r.incrementAndGet();
                                        }
                                    } else {
                                        nxfVar.r.incrementAndGet();
                                    }
                                }
                            }
                        }
                        nxfVar.b();
                    }
                    if ((qwfVar.a & 8) != 0 && (r24Var = nxfVar.g) != null) {
                        r24Var.a();
                        nxfVar.g = null;
                        nxfVar.D = 0;
                        break;
                    }
                }
                break;
            case 4:
                i.a((MyTracker.AttributionListener) this.b, (MyTrackerAttribution) this.c);
                break;
            case 5:
                ((t) this.b).b((b1) this.c);
                break;
            default:
                ((t) this.b).a((Boolean) this.c);
                break;
        }
    }
}
