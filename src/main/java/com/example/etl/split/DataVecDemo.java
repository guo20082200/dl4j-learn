package com.example.etl.split;

import org.datavec.api.records.reader.RecordReader;
import org.datavec.api.records.reader.impl.csv.CSVRecordReader;
import org.datavec.api.split.FileSplit;
import org.deeplearning4j.datasets.datavec.RecordReaderDataSetIterator;
import org.nd4j.linalg.dataset.DataSet;
import org.nd4j.linalg.dataset.api.iterator.DataSetIterator;

import java.io.File;

public class DataVecDemo {
    public static void main(String[] args) throws Exception {
        
        // 假设我们有一个包含了 4 个特征，1 个分类标签的 CSV 文件
        // 例如：5.1,3.5,1.4,0.2,0 (最后一列 0 代表类别)
        File csvFile = new File("iris.csv"); 
        
        // 如果你手头没有现成文件，可以先脑补它的逻辑，或者用几行伪数据测试

        // 1. InputSplit：定位文件
        FileSplit fileSplit = new FileSplit(csvFile);

        // 2. RecordReader：按行解析 CSV，跳过第一行（如果是表头的话，这里设为 0 表示不跳过）
        RecordReader recordReader = new CSVRecordReader(0, ',');
        recordReader.initialize(fileSplit);

        // 3. DataSetIterator：将文本流转换为张量迭代器
        int batchSize = 10;     // 每次喂给网络 10 条数据
        int labelIndex = 4;     // 标签（Label）在 CSV 中的索引位置（从 0 开始算，第 5 列是标签）
        int numClasses = 3;     // 这是一个 3 分类问题

        // RecordReaderDataSetIterator 会自动把标签列转换为 One-Hot 编码
        DataSetIterator iterator = new RecordReaderDataSetIterator(recordReader, batchSize, labelIndex, numClasses);

        // 4. 验证查看：数据是如何被转换成底层矩阵的
        System.out.println("====== 开始通过 DataVec 提取张量 ======");
        while (iterator.hasNext()) {
            DataSet nextDataSet = iterator.next();
            
            // 获取特征矩阵 (Features) 和 标签矩阵 (Labels)
            // 它们底层都是 ND4J 的 INDArray
            System.out.println("--- 当前 Batch 的特征矩阵形状 (Shape) ---");
            System.out.println(nextDataSet.getFeatures().shapeInfoToString());
            
            System.out.println("--- 当前 Batch 的特征数据示例 (前2行) ---");
            // 打印张量内容
            System.out.println(nextDataSet.getFeatures()); 
            
            System.out.println("--- 当前 Batch 的标签矩阵 (One-Hot 形式) ---");
            System.out.println(nextDataSet.getLabels());
            
            break; // 我们只看第一个 Batch 即可
        }
    }
}