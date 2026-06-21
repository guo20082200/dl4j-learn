package com.example.etl.split;

import org.datavec.api.split.CollectionInputSplit;
import org.datavec.api.split.InputSplit;
import org.datavec.api.split.TransformSplit;

import java.net.URI;
import java.util.List;

import static java.util.Arrays.asList;

/**
 * {@link org.datavec.api.split.TransformSplit} is an InputSplit implementation that maps the URIs of a given
 * {@link org.datavec.api.split.BaseInputSplit} to new URIs. It's useful when features and labels are in different
 * files sharing a common naming scheme, and the name of the output file can be determined given the name of the
 * input file.
 *
 * It takes a {@link org.datavec.api.split.BaseInputSplit} or its implementation and transforms it based on the
 * given {@link org.datavec.api.split.TransformSplit.URITransform}
 */

/**
 * TransformSplit 是一个强力的辅助工具，它不改变文件内容，只改变文件的定位路径。
 * 它是你在 DataVec 中处理复杂、多路径、非结构化数据集（如图像、音视频）时，保持特征和标签同步的关键组件。
 *
 * 它不负责文件内容的读取，只负责路径的映射。
 * 它的核心价值在于，当数据之间存在规律性的路径对应关系时，可以非常优雅、高效地解决配对问题，避免了手动维护映射表的麻烦。
 *
 *
 * 你可能会问：我直接创建两个 FileSplit 分别读取两个文件夹不行吗？
 * 顺序无法保证：直接读取两个文件夹，操作系统返回文件的顺序可能不一致，导致特征和标签错位（比如图片 A 对应了图片 B 的标签）。
 * 严格的一对一映射：TransformSplit 严格基于特征文件的路径进行实时转换，百分之百保证了特征和标签在批处理（Batch）中的顺序一致性。
 */

public class Ex04_TransformSplitExample {
    public static void main(String[] args) throws Exception {
        List<URI> inputFiles1 = asList(new URI("file:///foo/bar/../0.csv"), new URI("file:///foo/1.csv"));

        /*
          For the above files list, we can normalize the URI through URI#normalize by implementing the URITransform
          interface as follows:
         */
        TransformSplit.URITransform normalizeUriTransform = uri -> uri.normalize();

        TransformSplit transformSplit1 = new TransformSplit(new CollectionInputSplit(inputFiles1), normalizeUriTransform);

        /*
          The following URIs will have their ".." substrings striped off of them.
         */
        System.out.println("--------------- Example 1: Normalizing URIs ---------------");
        URI[] transformSplit1Uris = transformSplit1.locations();
        for (int i = 0; i < transformSplit1Uris.length; i++) {
            System.out.println(String.format("%s -> %s", inputFiles1.get(i), transformSplit1Uris[i]));
        }
        System.out.println("------------------------------------------------------------\n\n\n");

        /*----------------------------------------------*/

        List<URI> inputFiles2 = asList(new URI("file:///foo/1-in.csv"), new URI("file:///foo/2-in.csv"));

        /*
          TransformSplit also provides a default implementation of URITransform which replaces a search string with a
          replace string through TransformSplit#ofSearchReplace. It can be used as follows:
         */
        InputSplit transformSplit2 = TransformSplit.ofSearchReplace(new CollectionInputSplit(inputFiles2),
            "-in.csv",
            "-out.csv");

        /*
          The following URIs will have their "-in.csv" substrings replaced with "-out.csv"
         */
        System.out.println("--------------- Example 2: Replacing substrings in URIs ---------------");
        URI[] transformSplit2Uris = transformSplit2.locations();
        for (int i = 0; i < transformSplit2Uris.length; i++) {
            System.out.println(String.format("%s -> %s", inputFiles2.get(i), transformSplit2Uris[i]));
        }
        System.out.println("------------------------------------------------------------\n\n\n");
    }
}
