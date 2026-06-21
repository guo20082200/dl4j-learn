package com.example;

import org.deeplearning4j.nn.conf.MultiLayerConfiguration;
import org.deeplearning4j.nn.conf.NeuralNetConfiguration;
import org.deeplearning4j.nn.conf.layers.DenseLayer;
import org.deeplearning4j.nn.conf.layers.OutputLayer;
import org.deeplearning4j.nn.multilayer.MultiLayerNetwork;
import org.deeplearning4j.optimize.listeners.ScoreIterationListener;
import org.nd4j.evaluation.classification.Evaluation;
import org.nd4j.linalg.api.ndarray.INDArray;
import org.nd4j.linalg.dataset.DataSet;
import org.nd4j.linalg.factory.Nd4j;
import org.nd4j.linalg.learning.config.Sgd;
import org.nd4j.linalg.lossfunctions.LossFunctions;
import org.nd4j.linalg.activations.Activation;

public class XorDemo {
    public static void main(String[] args) {
        
        System.out.println("====== 正在加载 M4 芯片硬件加速的底层 ND4J 算子... ======");

        // 1. 准备数据（这里体现了 ND4J 在堆外内存中创建张量）
        // 输入：XOR 的 4 种输入组合 (0,0), (0,1), (1,0), (1,1)
        INDArray input = Nd4j.create(new double[][]{
                {0.0, 0.0},
                {0.0, 1.0},
                {1.0, 0.0},
                {1.0, 1.0}
        });
        
        // 标签：对应的期望输出 (0), (1), (1), (0)
        INDArray labels = Nd4j.create(new double[][]{
                {0.0},
                {1.0},
                {1.0},
                {0.0}
        });

        // 封装成 DL4J 标准的 DataSet 数据集对象
        DataSet dataSet = new DataSet(input, labels);

        // 2. 构建计算图和网络拓扑结构（严谨的链式配置）
        MultiLayerConfiguration conf = new NeuralNetConfiguration.Builder()
                .seed(1234) // 固定随机种子以确保结果可复现
                .updater(new Sgd(0.5)) // 使用随机梯度下降优化器，学习率设为 0.5
                .list()
                // 隐藏层：输入 2 个节点，输出 4 个节点，激活函数为 Sigmoid
                .layer(0, new DenseLayer.Builder()
                        .nIn(2)
                        .nOut(4)
                        .activation(Activation.SIGMOID)
                        .build())
                // 输出层：输入 4 个节点，输出 1 个节点，使用均方误差(MSE)损失函数
                .layer(1, new OutputLayer.Builder(LossFunctions.LossFunction.MSE)
                        .nIn(4)
                        .nOut(1)
                        .activation(Activation.SIGMOID)
                        .build())
                .build();

        // 3. 初始化网络模型
        MultiLayerNetwork model = new MultiLayerNetwork(conf);
        model.init();
        
        // 打印监听器：每隔 100 次迭代在控制台打印一次 Loss（分数）
        model.setListeners(new ScoreIterationListener(100));

        // 4. 开始训练循环（手动迭代 2000 轮）
        System.out.println("开始在 JVM 中训练模型...");
        for (int i = 0; i < 2000; i++) {
            model.fit(dataSet);
        }
        System.out.println("训练完成！\n");

        // 5. 模型推理与评估
        System.out.println("====== 推理验证 ======");
        INDArray output = model.output(input);
        System.out.println("测试输入:\n" + input);
        System.out.println("网络预测输出（概率）:\n" + output);

        // 打印评估报告
        System.out.println("\n====== 评估报告 ======");
        Evaluation eval = new Evaluation(1); // 1个分类输出
        eval.eval(labels, output);
        System.out.println(eval.stats());
    }
}