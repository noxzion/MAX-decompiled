package defpackage;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import ru.ok.tamtam.nano.ProtoException;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public abstract class k07 {
    public static l07 a(byte[] bArr) throws ProtoException {
        try {
            Tasks.InvalidateAndDownloadAudio invalidateAndDownloadAudio = (Tasks.InvalidateAndDownloadAudio) gr8.mergeFrom(new Tasks.InvalidateAndDownloadAudio(), bArr);
            tde tdeVar = new tde();
            Tasks.FileDownload fileDownload = invalidateAndDownloadAudio.fileDownload;
            tdeVar.a = fileDownload.messageId;
            tdeVar.b = fileDownload.attachId;
            tdeVar.c = fileDownload.videoId;
            tdeVar.d = fileDownload.audioId;
            tdeVar.e = fileDownload.mp4GifId;
            tdeVar.f = fileDownload.stickerId;
            tdeVar.j = fileDownload.fileId;
            tdeVar.k = fileDownload.fileName;
            tdeVar.g = fileDownload.url;
            tdeVar.h = fileDownload.notifyProgress;
            tdeVar.i = fileDownload.checkAutoloadConnection;
            tdeVar.l = fileDownload.invalidateCount;
            tdeVar.m = fileDownload.useOriginalExtension;
            tdeVar.n = fileDownload.notCopyVideoToGallery;
            return new l07(invalidateAndDownloadAudio.requestId, invalidateAndDownloadAudio.outputPath, invalidateAndDownloadAudio.chatServerId, invalidateAndDownloadAudio.serverMessageId, new ude(tdeVar));
        } catch (InvalidProtocolBufferNanoException e) {
            throw new ProtoException(e);
        }
    }
}
